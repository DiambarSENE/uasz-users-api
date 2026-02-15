# Définir l'image de base
FROM openjdk:11

# Définir l'auteur du fichier
LABEL maintainer="Diambar SENE d.sene2005@gmail.com"

# Définir le répertoire de travail
WORKDIR /app

# Copier les fichiers jar et les ressources nécessaires dans le répertoire de travail
COPY target/uasz-users-api-0.0.1-SNAPSHOT.jar /app/uasz-users-api-0.0.1-SNAPSHOT.jar
COPY src/main/resources /app/resources

# Exposer le port sur lequel le serveur sera accessible
EXPOSE 8080

# Définir la commande pour lancer l'application
ENTRYPOINT ["java", "-jar", "uasz-users-api-0.0.1-SNAPSHOT.jar"]