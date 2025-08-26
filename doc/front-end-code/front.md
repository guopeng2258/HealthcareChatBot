1、安装Node.js
Node.js是一个基于JavaScript引擎的服务器端环境，前端项目在开发环境下要基于Node.js来运行
安装：node-v18.17.1-x64.msi2、配置npm镜像
2、配置npm镜像
打开命令行，配置依赖的下载使用阿里镜像
npm config set registry https://registry.npmmirror.com
3、运行前端项目
进入项目目录，执行下面的命令启动项目：
解压 zip文件
cd xiaozhi-ui
npm i
npm run dev

前端项目运行在5173端口，打开浏览器访问 http://localhost:5173