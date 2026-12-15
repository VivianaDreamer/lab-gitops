FROM tomcat:9.0-jdk21-temurin
RUN mkdir -p /usr/local/tomcat/webapps/ROOT
COPY arranque.sh /arranque.sh
RUN chmod +x /arranque.sh
ENTRYPOINT [ "/arranque.sh" ]