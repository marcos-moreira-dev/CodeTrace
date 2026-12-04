#requires -Version 5.1
[CmdletBinding()] param([switch]$SkipDocker)
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$run=[Guid]::NewGuid().ToString('N')
$temp=Join-Path ([IO.Path]::GetTempPath()) ("ct-labs-"+$run)
$logs=Join-Path $temp 'logs'
$reports=Join-Path $root 'reports'
New-Item -ItemType Directory -Force -Path $logs,$reports | Out-Null
$zip=Join-Path $reports ("CodeTrace-learning-feedback-"+$run+".zip")
$name="ct-labs-"+$run
$failed=$false
$containerCreated=$false
function Invoke-Checked([string]$exe,[string[]]$arguments,[string]$log){
  if(-not (Get-Command $exe -ErrorAction SilentlyContinue)){throw "Missing command: $exe"}
  $ErrorActionPreference='Continue' # Native stderr may contain normal Maven/Docker progress.
  & $exe @arguments 2>&1 | ForEach-Object { "$_" } | Tee-Object -FilePath (Join-Path $logs $log) -Append | Out-Host
  if($LASTEXITCODE -ne 0){throw "$exe failed ($LASTEXITCODE); see $log"}
}
try {
  foreach($lab in @('javaFX21','spring-boot4','spring-boot4\projects\02-crud-memory','spring-boot4\projects\03-dependency-injection','spring-boot4\projects\04-validation-errors','spring-boot4\projects\05-http-client','spring-boot4\projects\06-modular-monolith')){
    $label=$lab -replace '[\\/]','-'
    try{
      $copy=Join-Path $temp $label
      Copy-Item -LiteralPath (Join-Path $root "learning-labs\$lab") -Destination $copy -Recurse
      Push-Location $copy
      try{Invoke-Checked 'mvn.cmd' @('-B','test') "$label.log"; "$lab PASS" | Add-Content (Join-Path $logs 'result.txt')}finally{if(Test-Path 'target/surefire-reports'){Copy-Item 'target/surefire-reports' (Join-Path $logs "$label-junit") -Recurse};Pop-Location}
    }catch{$failed=$true; "$lab FAILED: $_" | Add-Content (Join-Path $logs 'result.txt')}
  }
  if($SkipDocker){'PostgreSQL SKIPPED by request' | Add-Content (Join-Path $logs 'result.txt')}
  else{
    try{
      Invoke-Checked 'docker' @('info','--format','{{.ServerVersion}}') 'docker.log'
      Invoke-Checked 'docker' @('run','-d','--name',$name,'--label',"codetrace.learning.run=$run",'-e','POSTGRES_PASSWORD=learning-only','-e','POSTGRES_DB=practice','postgres:18') 'docker.log'
      $containerCreated=$true
      $ready=$false
      for($i=0;$i -lt 60;$i++){& docker exec $name pg_isready -h 127.0.0.1 -U postgres -d practice 2>$null | Out-Null;if($LASTEXITCODE -eq 0){$ready=$true;break};Start-Sleep -Seconds 1}
      if(-not $ready){throw 'PostgreSQL did not become ready'}
      foreach($file in @('01_schema.sql','02_seed.sql','03_queries.sql','04_checks.sql')){
        Invoke-Checked 'docker' @('cp',(Join-Path $root "learning-labs\postgresql18\$file"),"${name}:/tmp/$file") 'docker.log'
        Invoke-Checked 'docker' @('exec',$name,'psql','-X','-v','ON_ERROR_STOP=1','-U','postgres','-d','practice','-f',"/tmp/$file") 'postgresql.log'
      }
      # Execute each independent teaching unit against the same disposable database.
      foreach($unit in @('02-tables','03-constraints','04-crud','05-queries','06-joins','07-aggregates','08-views','09-transactions','10-indexes')){
        $exercise=Join-Path $root "learning-labs\postgresql18\units\$unit\exercise.sql"
        $remote="/tmp/$unit.sql"
        Invoke-Checked 'docker' @('cp',$exercise,"${name}:$remote") 'docker.log'
        Invoke-Checked 'docker' @('exec',$name,'psql','-X','-v','ON_ERROR_STOP=1','-U','postgres','-d','practice','-f',$remote) "postgresql-$unit.log"
        "PostgreSQL $unit PASS" | Add-Content (Join-Path $logs 'result.txt')
      }
      'PostgreSQL PASS' | Add-Content (Join-Path $logs 'result.txt')
    }catch{$failed=$true;"PostgreSQL FAILED: $_" | Add-Content (Join-Path $logs 'result.txt')}
    finally{
      if($containerCreated){try{Invoke-Checked 'docker' @('rm','-f','-v',$name) 'docker-cleanup.log'}catch{$failed=$true;"Cleanup FAILED; remove only $name manually: $_" | Add-Content (Join-Path $logs 'result.txt')}}
    }
  }
}finally{
  "Overall failure: $failed; Docker skipped: $SkipDocker" | Add-Content (Join-Path $logs 'result.txt')
  Compress-Archive -Path (Join-Path $logs '*') -DestinationPath $zip -Force
  Remove-Item -LiteralPath $temp -Recurse -Force
  Write-Host "Feedback ZIP: $zip"
}
if($failed){exit 1}

