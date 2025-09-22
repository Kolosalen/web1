FROM httpd:latest

WORKDIR /app

RUN mkdir /app/bin/
RUN touch /app/bin/server.fcgi

COPY ./mod_fastcgi.so /app/mod_fastcgi.so
COPY ./httpd-docker.conf /usr/local/apache2/conf/httpd.conf
