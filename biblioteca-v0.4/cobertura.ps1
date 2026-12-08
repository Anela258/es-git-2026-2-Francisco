.\testar.ps1
java -javaagent:lib/jacocoagent.jar=destfile=cobertura/jacoco.exec,append=false -jar lib/junit-platform-console-standalone.jar execute --class-path "out/main;out/test" --scan-class-path
java -jar lib/jacococli.jar report cobertura/jacoco.exec --classfiles out/main --sourcefiles src --html cobertura/html
Start-Process cobertura/html/index.html