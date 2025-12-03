FROM node

WORKDIR  /urs/src/myapp

COPY . /urs/src/myapp

EXPOSE 3000

ENTRYPOINT ["npm","start"]
  