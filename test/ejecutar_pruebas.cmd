@echo off
rem Ejecuta las 75 pruebas unitarias TDD de SmartCampus (JUnit 4 + Maven)
cd /d "%~dp0"
call mvn -B clean test
set RESULTADO=%ERRORLEVEL%
echo.
echo ================= RESUMEN POR INTEGRANTE =================
powershell -NoProfile -Command "$t=0;$f=0;$e=0;$s=0; foreach($d in Get-ChildItem -Directory){ $x=Get-ChildItem (Join-Path $d.FullName 'target\surefire-reports\TEST-*.xml') -ErrorAction SilentlyContinue | ForEach-Object {([xml](Get-Content $_.FullName)).testsuite}; if($x){ $n=($x|Measure-Object tests -Sum).Sum; $fa=($x|Measure-Object failures -Sum).Sum; $er=($x|Measure-Object errors -Sum).Sum; $sk=($x|Measure-Object skipped -Sum).Sum; '{0,-30} Tests run: {1}, Failures: {2}, Errors: {3}, Skipped: {4}' -f $d.Name,$n,$fa,$er,$sk; $t+=$n;$f+=$fa;$e+=$er;$s+=$sk } }; '-'*58; '{0,-30} Tests run: {1}, Failures: {2}, Errors: {3}, Skipped: {4}' -f 'TOTAL',$t,$f,$e,$s"
echo ==========================================================
if %RESULTADO%==0 (echo BUILD SUCCESS) else (echo BUILD FAILURE)
exit /b %RESULTADO%
