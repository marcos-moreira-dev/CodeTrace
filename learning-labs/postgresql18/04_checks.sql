DO $$ BEGIN
 IF (SELECT SUM(quantity) FROM stock) IS DISTINCT FROM 16::bigint THEN RAISE EXCEPTION 'Unexpected total'; END IF;
 IF (SELECT COUNT(*) FROM product p WHERE NOT EXISTS(SELECT 1 FROM stock s WHERE s.product_id=p.id)) <> 1 THEN RAISE EXCEPTION 'Unexpected missing stock'; END IF;
 BEGIN INSERT INTO stock VALUES(3,1,-1); RAISE EXCEPTION 'Negative stock accepted'; EXCEPTION WHEN check_violation THEN NULL; END;
END $$;
BEGIN;
UPDATE stock SET quantity=quantity-1 WHERE product_id=1 AND branch_id=1;
UPDATE stock SET quantity=quantity+1 WHERE product_id=1 AND branch_id=2;
DO $$ BEGIN IF (SELECT SUM(quantity) FROM stock WHERE product_id=1) IS DISTINCT FROM 8::bigint THEN RAISE EXCEPTION 'Transfer failed'; END IF; END $$;
ROLLBACK;
DO $$ BEGIN IF (SELECT quantity FROM stock WHERE product_id=1 AND branch_id=1) IS DISTINCT FROM 5 THEN RAISE EXCEPTION 'Rollback failed'; END IF; END $$;
