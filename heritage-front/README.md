# charging_station

## Project setup
```
npm install
```

### Compiles and hot-reloads for development
```
npm run serve
```

### Compiles and minifies for production
```
npm run build
```

### Lints and fixes files
```
npm run lint
```

### Customize configuration
See [Configuration Reference](https://cli.vuejs.org/config/).

```
charging_station
├─ .env.development
├─ .env.production
├─ .eslintrc.js
├─ .prettierrc
├─ babel.config.js
├─ hs_err_pid12860.log
├─ hs_err_pid21216.log
├─ hs_err_pid21768.log
├─ hs_err_pid26516.log
├─ hs_err_pid28080.log
├─ hs_err_pid29264.log
├─ hs_err_pid31428.log
├─ hs_err_pid32880.log
├─ hs_err_pid3604.log
├─ hs_err_pid38012.log
├─ hs_err_pid41248.log
├─ hs_err_pid9492.log
├─ jsconfig.json
├─ package-lock.json
├─ package.json
├─ public
│  ├─ favicon.ico
│  └─ index.html
├─ README.md
├─ replay_pid12860.log
├─ replay_pid21216.log
├─ replay_pid21768.log
├─ replay_pid26516.log
├─ replay_pid28080.log
├─ replay_pid29264.log
├─ replay_pid31428.log
├─ replay_pid32880.log
├─ replay_pid3604.log
├─ replay_pid38012.log
├─ replay_pid41248.log
├─ replay_pid9492.log
├─ src
│  ├─ api
│  │  ├─ chagre.js
│  │  ├─ charge.js
│  │  ├─ station.js
│  │  ├─ statistics.js
│  │  └─ user.js
│  ├─ App.vue
│  ├─ assets
│  │  └─ logo.png
│  ├─ components
│  │  └─ HelloWorld.vue
│  ├─ main.js
│  ├─ nginx.conf
│  ├─ router
│  │  └─ index.js
│  ├─ store
│  │  ├─ index.js
│  │  └─ user.js
│  ├─ types
│  │  └─ api.d.ts
│  ├─ utils
│  │  └─ request.js
│  └─ views
│     ├─ dashboard.vue
│     ├─ Layout.vue
│     ├─ List.vue
│     ├─ login.vue
│     ├─ Monitor.vue
│     └─ station
│        └─ List.vue
├─ Test2
│  ├─ account
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ AccountApp.java
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ AccountController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  ├─ AccountDao.java
│  │  │  │  │        │  └─ AccountFlowDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  ├─ AccountEntity.java
│  │  │  │  │        │  └─ AccountFlowEntity.java
│  │  │  │  │        └─ service
│  │  │  │  │           ├─ AccountService.java
│  │  │  │  │           └─ impl
│  │  │  │  │              └─ AccountServiceImpl.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ mapper
│  │  │  │     │  ├─ AccountFlowMapper.xml
│  │  │  │     │  └─ AccountMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ accounts.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ AccountApp.class
│  │     │  │     ├─ controller
│  │     │  │     │  └─ AccountController.class
│  │     │  │     ├─ dao
│  │     │  │     │  ├─ AccountDao.class
│  │     │  │     │  └─ AccountFlowDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  ├─ AccountEntity.class
│  │     │  │     │  └─ AccountFlowEntity.class
│  │     │  │     └─ service
│  │     │  │        ├─ AccountService.class
│  │     │  │        └─ impl
│  │     │  │           └─ AccountServiceImpl.class
│  │     │  ├─ mapper
│  │     │  │  ├─ AccountFlowMapper.xml
│  │     │  │  └─ AccountMapper.xml
│  │     │  └─ sql
│  │     │     └─ accounts.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  ├─ address
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ AddressApp.java
│  │  │  │  │        ├─ common
│  │  │  │  │        ├─ config
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ AddressController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  └─ AddressDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  └─ AddressEntity.java
│  │  │  │  │        └─ service
│  │  │  │  │           ├─ AddressService.java
│  │  │  │  │           ├─ feign
│  │  │  │  │           └─ impl
│  │  │  │  │              └─ AddressServiceImpl.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ mapper
│  │  │  │     │  └─ AddressMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ addresses.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ AddressApp.class
│  │     │  │     ├─ common
│  │     │  │     ├─ config
│  │     │  │     ├─ controller
│  │     │  │     │  └─ AddressController.class
│  │     │  │     ├─ dao
│  │     │  │     │  └─ AddressDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  └─ AddressEntity.class
│  │     │  │     └─ service
│  │     │  │        ├─ AddressService.class
│  │     │  │        ├─ feign
│  │     │  │        └─ impl
│  │     │  │           └─ AddressServiceImpl.class
│  │     │  ├─ mapper
│  │     │  │  └─ AddressMapper.xml
│  │     │  └─ sql
│  │     │     └─ addresses.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  ├─ charge
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ ChargeApp.java
│  │  │  │  │        ├─ common
│  │  │  │  │        ├─ config
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ ChargerController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  └─ ChargerDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  └─ ChargerEntity.java
│  │  │  │  │        └─ service
│  │  │  │  │           ├─ ChargerService.java
│  │  │  │  │           ├─ feign
│  │  │  │  │           └─ impl
│  │  │  │  │              └─ ChargerServiceImpl.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ mapper
│  │  │  │     │  └─ ChargerMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ chargers.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ ChargeApp.class
│  │     │  │     ├─ common
│  │     │  │     ├─ config
│  │     │  │     ├─ controller
│  │     │  │     │  └─ ChargerController.class
│  │     │  │     ├─ dao
│  │     │  │     │  └─ ChargerDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  └─ ChargerEntity.class
│  │     │  │     └─ service
│  │     │  │        ├─ ChargerService.class
│  │     │  │        ├─ feign
│  │     │  │        └─ impl
│  │     │  │           └─ ChargerServiceImpl.class
│  │     │  ├─ mapper
│  │     │  │  └─ ChargerMapper.xml
│  │     │  └─ sql
│  │     │     └─ chargers.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  ├─ hs_err_pid22296.log
│  ├─ hs_err_pid23804.log
│  ├─ hs_err_pid37832.log
│  ├─ hs_err_pid784.log
│  ├─ hs_err_pid9932.log
│  ├─ order
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ common
│  │  │  │  │        ├─ config
│  │  │  │  │        │  └─ FeignConfig.java
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ OrderController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  └─ OrderDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  └─ OrderEntity.java
│  │  │  │  │        ├─ OrderApp.java
│  │  │  │  │        └─ service
│  │  │  │  │           ├─ feign
│  │  │  │  │           ├─ impl
│  │  │  │  │           │  └─ OrderServiceImpl.java
│  │  │  │  │           └─ OrderService.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ bootstrap.yml.bak
│  │  │  │     ├─ mapper
│  │  │  │     │  └─ OrderMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ orders.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ bootstrap.yml.bak
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ common
│  │     │  │     ├─ config
│  │     │  │     │  └─ FeignConfig.class
│  │     │  │     ├─ controller
│  │     │  │     │  └─ OrderController.class
│  │     │  │     ├─ dao
│  │     │  │     │  └─ OrderDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  └─ OrderEntity.class
│  │     │  │     ├─ OrderApp.class
│  │     │  │     └─ service
│  │     │  │        ├─ feign
│  │     │  │        ├─ impl
│  │     │  │        │  └─ OrderServiceImpl.class
│  │     │  │        └─ OrderService.class
│  │     │  ├─ mapper
│  │     │  │  └─ OrderMapper.xml
│  │     │  └─ sql
│  │     │     └─ orders.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  ├─ order.iml
│  ├─ pay
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ common
│  │  │  │  │        ├─ config
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ PaymentController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  └─ PaymentDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  └─ PaymentEntity.java
│  │  │  │  │        ├─ PayApp.java
│  │  │  │  │        └─ service
│  │  │  │  │           ├─ feign
│  │  │  │  │           ├─ impl
│  │  │  │  │           │  └─ PaymentServiceImpl.java
│  │  │  │  │           └─ PaymentService.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ mapper
│  │  │  │     │  └─ PaymentMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ payments.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ common
│  │     │  │     ├─ config
│  │     │  │     ├─ controller
│  │     │  │     │  └─ PaymentController.class
│  │     │  │     ├─ dao
│  │     │  │     │  └─ PaymentDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  └─ PaymentEntity.class
│  │     │  │     ├─ PayApp.class
│  │     │  │     └─ service
│  │     │  │        ├─ feign
│  │     │  │        ├─ impl
│  │     │  │        │  └─ PaymentServiceImpl.class
│  │     │  │        └─ PaymentService.class
│  │     │  ├─ mapper
│  │     │  │  └─ PaymentMapper.xml
│  │     │  └─ sql
│  │     │     └─ payments.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  ├─ pom.xml
│  ├─ station
│  │  ├─ pom.xml
│  │  ├─ src
│  │  │  ├─ main
│  │  │  │  ├─ java
│  │  │  │  │  └─ com
│  │  │  │  │     └─ edu
│  │  │  │  │        ├─ common
│  │  │  │  │        ├─ config
│  │  │  │  │        ├─ controller
│  │  │  │  │        │  └─ StationController.java
│  │  │  │  │        ├─ dao
│  │  │  │  │        │  └─ StationDao.java
│  │  │  │  │        ├─ entity
│  │  │  │  │        │  └─ StationEntity.java
│  │  │  │  │        ├─ service
│  │  │  │  │        │  ├─ feign
│  │  │  │  │        │  ├─ impl
│  │  │  │  │        │  │  └─ StationServiceImpl.java
│  │  │  │  │        │  └─ StationService.java
│  │  │  │  │        └─ StationApp.java
│  │  │  │  └─ resources
│  │  │  │     ├─ bootstrap.properties
│  │  │  │     ├─ mapper
│  │  │  │     │  └─ StationMapper.xml
│  │  │  │     └─ sql
│  │  │  │        └─ stations.sql
│  │  │  └─ test
│  │  │     └─ java
│  │  └─ target
│  │     ├─ classes
│  │     │  ├─ bootstrap.properties
│  │     │  ├─ com
│  │     │  │  └─ edu
│  │     │  │     ├─ common
│  │     │  │     ├─ config
│  │     │  │     ├─ controller
│  │     │  │     │  └─ StationController.class
│  │     │  │     ├─ dao
│  │     │  │     │  └─ StationDao.class
│  │     │  │     ├─ entity
│  │     │  │     │  └─ StationEntity.class
│  │     │  │     ├─ service
│  │     │  │     │  ├─ feign
│  │     │  │     │  ├─ impl
│  │     │  │     │  │  └─ StationServiceImpl.class
│  │     │  │     │  └─ StationService.class
│  │     │  │     └─ StationApp.class
│  │     │  ├─ mapper
│  │     │  │  └─ StationMapper.xml
│  │     │  └─ sql
│  │     │     └─ stations.sql
│  │     ├─ generated-sources
│  │     │  └─ annotations
│  │     ├─ generated-test-sources
│  │     │  └─ test-annotations
│  │     └─ test-classes
│  └─ user
│     ├─ pom.xml
│     ├─ src
│     │  ├─ main
│     │  │  ├─ java
│     │  │  │  └─ com
│     │  │  │     └─ edu
│     │  │  │        ├─ common
│     │  │  │        ├─ config
│     │  │  │        ├─ controller
│     │  │  │        │  └─ UserController.java
│     │  │  │        ├─ dao
│     │  │  │        │  └─ UserDao.java
│     │  │  │        ├─ entity
│     │  │  │        │  └─ UserEntity.java
│     │  │  │        ├─ service
│     │  │  │        │  ├─ feign
│     │  │  │        │  ├─ impl
│     │  │  │        │  │  └─ UserServiceImpl.java
│     │  │  │        │  └─ UserService.java
│     │  │  │        └─ UserApp.java
│     │  │  └─ resources
│     │  │     ├─ bootstrap.properties
│     │  │     ├─ mapper
│     │  │     │  └─ UserMapper.xml
│     │  │     └─ sql
│     │  │        └─ users.sql
│     │  └─ test
│     │     └─ java
│     └─ target
│        ├─ classes
│        │  ├─ bootstrap.properties
│        │  ├─ com
│        │  │  └─ edu
│        │  │     ├─ common
│        │  │     ├─ config
│        │  │     ├─ controller
│        │  │     │  └─ UserController.class
│        │  │     ├─ dao
│        │  │     │  └─ UserDao.class
│        │  │     ├─ entity
│        │  │     │  └─ UserEntity.class
│        │  │     ├─ service
│        │  │     │  ├─ feign
│        │  │     │  ├─ impl
│        │  │     │  │  └─ UserServiceImpl.class
│        │  │     │  └─ UserService.class
│        │  │     └─ UserApp.class
│        │  ├─ mapper
│        │  │  └─ UserMapper.xml
│        │  └─ sql
│        │     └─ users.sql
│        ├─ generated-sources
│        │  └─ annotations
│        ├─ generated-test-sources
│        │  └─ test-annotations
│        └─ test-classes
├─ vue.config.js
└─ 接口列表.md

```