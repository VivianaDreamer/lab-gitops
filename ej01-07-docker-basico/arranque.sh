#!/bin/sh
# Escribe la página usando variables de entorno y luego arranca Tomcat
cat > /usr/local/tomcat/webapps/ROOT/index.html <<EOF
<!DOCTYPE html>
<html lang="es"><head><meta charset="UTF-8"></head>
<body>
  <h1>Ambiente: ${AMBIENTE:-sin definir}</h1>
  <p>Mensaje: ${MENSAJE:-sin mensaje}</p>
</body></html>
EOF
exec catalina.sh run