if (Test-Path out) { Remove-Item -Recurse -Force out }
$codigo = @((Get-ChildItem src -Recurse -Filter *.java).FullName)
javac -encoding UTF-8 -d out/main $codigo
$testes = @((Get-ChildItem test -Recurse -Filter *.java).FullName)
javac -encoding UTF-8 -d out/test -cp "out/main;lib/junit-platform-console-standalone.jar" $testes
java -jar lib/junit-platform-console-standalone.jar execute --class-path "out/main;out/test" --scan-class-path