FROM node:16-alpine
WORKDIR /app

COPY package.json yarn.lock ./
RUN yarn install --frozen-lockfile

COPY . .
RUN yarn build

RUN npm install -g serve@14.2.4

EXPOSE 80

CMD ["serve", "-s", "build", "-l", "80"]