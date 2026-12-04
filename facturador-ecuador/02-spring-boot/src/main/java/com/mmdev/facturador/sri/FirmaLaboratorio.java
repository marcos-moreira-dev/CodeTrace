package com.mmdev.facturador.sri;

import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.util.*;
import javax.xml.XMLConstants;
import javax.xml.crypto.dom.DOMStructure;
import javax.xml.crypto.dsig.*;
import javax.xml.crypto.dsig.dom.*;
import javax.xml.crypto.dsig.spec.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

/**
 * Firma de estudio sobre muestras estructurales, NO un firmador fiscal certificado.
 * JSR 105 + propiedades XAdES 1.3.2, RSA-SHA256. Sin red ni claves de clientes.
 */
public final class FirmaLaboratorio {
    static final String DS=XMLSignature.XMLNS;
    static final String XADES="http://uri.etsi.org/01903/v1.3.2#";
    static final String TIPO="http://uri.etsi.org/01903#SignedProperties";
    static final String CERT="CN=CodeTrace LAB NO VALIDO";
    private final XMLSignatureFactory fabrica=XMLSignatureFactory.getInstance("DOM");

    public record Credencial(PrivateKey clave,X509Certificate certificado) {}

    public static Credencial cargar(Path archivo,char[] clave) throws Exception {
        var ks=KeyStore.getInstance("PKCS12");
        try(var in=Files.newInputStream(archivo)) { ks.load(in,clave); }
        var cert=(X509Certificate)ks.getCertificate("laboratorio");
        if(cert==null || !CERT.equals(cert.getSubjectX500Principal().getName()))
            throw new IllegalArgumentException("Solo se admite certificado del laboratorio");
        cert.checkValidity();
        cert.verify(cert.getPublicKey()); // autofirmado; no equivale a confianza de una CA
        return new Credencial((PrivateKey)ks.getKey("laboratorio",clave),cert);
    }

    public byte[] firmar(boolean nota,Credencial credencial) throws Exception {
        // No se permite proporcionar XML de un contribuyente: la muestra es interna.
        Document doc=leer(MuestraXmlSri.generar(nota));
        Element raiz=doc.getDocumentElement();
        raiz.setIdAttribute("id",true);

        var digest=fabrica.newDigestMethod(DigestMethod.SHA256,null);
        var canon=fabrica.newTransform(CanonicalizationMethod.INCLUSIVE,(TransformParameterSpec)null);
        var env=fabrica.newTransform(Transform.ENVELOPED,(TransformParameterSpec)null);
        var referencias=List.of(
                fabrica.newReference("#comprobante",digest,List.of(env,canon),null,"ref-documento"),
                fabrica.newReference("#propiedades",digest,List.of(canon),TIPO,null),
                fabrica.newReference("#certificado",digest,List.of(canon),null,null));
        var info=fabrica.newSignedInfo(
                fabrica.newCanonicalizationMethod(CanonicalizationMethod.INCLUSIVE,(C14NMethodParameterSpec)null),
                fabrica.newSignatureMethod(SignatureMethod.RSA_SHA256,null),referencias);

        var ki=fabrica.getKeyInfoFactory();
        var certificado=credencial.certificado();
        var keyInfo=ki.newKeyInfo(List.of(ki.newX509Data(List.of(certificado))),"certificado");

        Element qp=doc.createElementNS(XADES,"xades:QualifyingProperties");
        qp.setAttributeNS(XMLConstants.XMLNS_ATTRIBUTE_NS_URI,"xmlns:xades",XADES);
        qp.setAttribute("Target","#firma-laboratorio");
        Element sp=hijo(qp,XADES,"xades:SignedProperties",null);
        sp.setAttribute("Id","propiedades");
        sp.setIdAttribute("Id",true);
        Element ssp=hijo(sp,XADES,"xades:SignedSignatureProperties",null);
        hijo(ssp,XADES,"xades:SigningTime",Instant.now().toString());
        Element sc=hijo(ssp,XADES,"xades:SigningCertificate",null);
        Element cert=hijo(sc,XADES,"xades:Cert",null);
        Element cd=hijo(cert,XADES,"xades:CertDigest",null);
        Element dm=hijo(cd,DS,"ds:DigestMethod",null);
        dm.setAttribute("Algorithm",DigestMethod.SHA256);
        hijo(cd,DS,"ds:DigestValue",Base64.getEncoder().encodeToString(
                MessageDigest.getInstance("SHA-256").digest(certificado.getEncoded())));
        Element issuer=hijo(cert,XADES,"xades:IssuerSerial",null);
        hijo(issuer,DS,"ds:X509IssuerName",certificado.getIssuerX500Principal().getName());
        hijo(issuer,DS,"ds:X509SerialNumber",certificado.getSerialNumber().toString());
        Element sdo=hijo(sp,XADES,"xades:SignedDataObjectProperties",null);
        Element format=hijo(sdo,XADES,"xades:DataObjectFormat",null);
        format.setAttribute("ObjectReference","#ref-documento");
        hijo(format,XADES,"xades:MimeType","text/xml");

        var objeto=fabrica.newXMLObject(List.of(new DOMStructure(qp)),null,null,null);
        var contexto=new DOMSignContext(credencial.clave(),raiz);
        contexto.setDefaultNamespacePrefix("ds");
        contexto.setIdAttributeNS(raiz,null,"id");
        contexto.setIdAttributeNS(sp,null,"Id");
        contexto.setProperty("org.jcp.xml.dsig.secureValidation",true);
        fabrica.newXMLSignature(info,keyInfo,List.of(objeto),"firma-laboratorio",null).sign(contexto);
        return escribir(doc);
    }

    /** Verifica exclusivamente el perfil generado en este laboratorio, con certificado esperado. */
    public boolean verificar(byte[] xml,X509Certificate esperado) throws Exception {
        esperado.checkValidity();
        Document doc=leer(xml);
        Element raiz=doc.getDocumentElement();
        if(!List.of("factura","notaCredito").contains(raiz.getTagName())
                || !"comprobante".equals(raiz.getAttribute("id"))) return false;
        Element firma=unico(doc,DS,"Signature");
        Element sp=unico(doc,XADES,"SignedProperties");
        Element ki=unico(doc,DS,"KeyInfo");
        if(firma.getParentNode()!=raiz || ki.getParentNode()!=firma
                || !"propiedades".equals(sp.getAttribute("Id"))
                || !"certificado".equals(ki.getAttribute("Id"))
                || !"firma-laboratorio".equals(firma.getAttribute("Id"))) return false;
        // Rechazar identificadores duplicados, incluso si el parser no los conoce como ID.
        Set<String> ids=new HashSet<>();
        NodeList nodos=doc.getElementsByTagName("*");
        for(int i=0;i<nodos.getLength();i++) {
            Element e=(Element)nodos.item(i);
            for(String attr:List.of("id","Id","ID")) {
                if(e.hasAttribute(attr) && !ids.add(e.getAttribute(attr))) return false;
            }
        }
        Element certificado=unico(doc,DS,"X509Certificate");
        if(!Arrays.equals(esperado.getEncoded(),Base64.getMimeDecoder()
                .decode(certificado.getTextContent()))) return false;

        var contexto=new DOMValidateContext(esperado.getPublicKey(),firma);
        contexto.setIdAttributeNS(raiz,null,"id");
        contexto.setIdAttributeNS(sp,null,"Id");
        contexto.setIdAttributeNS(ki,null,"Id");
        contexto.setProperty("org.jcp.xml.dsig.secureValidation",true);
        var permitido=Set.of("#comprobante","#propiedades","#certificado");
        var original=fabrica.getURIDereferencer();
        contexto.setURIDereferencer((ref,ctx)->{
            if(!permitido.contains(ref.getURI())) throw new javax.xml.crypto.URIReferenceException("URI no permitida");
            return original.dereference(ref,ctx);
        });
        var sig=fabrica.unmarshalXMLSignature(contexto);
        var si=sig.getSignedInfo();
        if(!SignatureMethod.RSA_SHA256.equals(si.getSignatureMethod().getAlgorithm())
                || !CanonicalizationMethod.INCLUSIVE.equals(si.getCanonicalizationMethod().getAlgorithm())
                || si.getReferences().size()!=3) return false;
        Set<String> vistas=new HashSet<>();
        for(var ref:si.getReferences()) {
            if(!permitido.contains(ref.getURI()) || !vistas.add(ref.getURI())
                    || !DigestMethod.SHA256.equals(ref.getDigestMethod().getAlgorithm())) return false;
            if("#propiedades".equals(ref.getURI()) && !TIPO.equals(ref.getType())) return false;
            var transforms=ref.getTransforms().stream().map(Transform::getAlgorithm).toList();
            if(!transforms.equals("#comprobante".equals(ref.getURI())
                    ?List.of(Transform.ENVELOPED,CanonicalizationMethod.INCLUSIVE)
                    :List.of(CanonicalizationMethod.INCLUSIVE))) return false;
        }
        return sig.validate(contexto);
    }

    static Document leer(byte[] xml) throws Exception {
        if(xml.length>2_000_000) throw new IllegalArgumentException("XML demasiado grande");
        var f=DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(true);
        f.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING,true);
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);
        f.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD,"");
        f.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA,"");
        return f.newDocumentBuilder().parse(new ByteArrayInputStream(xml));
    }

    private static Element unico(Document doc,String ns,String nombre) {
        var nodos=doc.getElementsByTagNameNS(ns,nombre);
        if(nodos.getLength()!=1) throw new IllegalArgumentException("Nodo no único: "+nombre);
        return (Element)nodos.item(0);
    }

    private static Element hijo(Element padre,String ns,String nombre,String valor) {
        Element e=padre.getOwnerDocument().createElementNS(ns,nombre);
        if(valor!=null)e.setTextContent(valor);
        padre.appendChild(e);
        return e;
    }

    static byte[] escribir(Document doc) throws Exception {
        var f=TransformerFactory.newInstance();
        f.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING,true);
        f.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD,"");
        f.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET,"");
        var t=f.newTransformer();
        t.setOutputProperty(OutputKeys.ENCODING,"UTF-8");
        t.setOutputProperty(OutputKeys.INDENT,"no"); // no alterar espacios tras firmar
        var out=new ByteArrayOutputStream();
        t.transform(new DOMSource(doc),new StreamResult(out));
        return out.toByteArray();
    }
}
