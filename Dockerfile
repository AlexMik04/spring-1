FROM tomcat:11.0-jdk21

RUN apt-get update && apt-get install -y default-mysql-client && rm -rf /var/lib/apt/lists/*

# Remove default Tomcat webapps
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy WAR as ROOT.war
COPY target/spring-1.war /usr/local/tomcat/webapps/ROOT.war

# Copy DB wait script
COPY wait-for-db.sh /wait-for-db.sh
RUN chmod +x /wait-for-db.sh

# Expose port 8080
EXPOSE 8080

# Start via wait-for-db script
CMD ["/wait-for-db.sh"]
