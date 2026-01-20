package org.aysf.feign.fallback;//package org.aysf.feign.fallback;
//
//import lombok.extern.slf4j.Slf4j;
//import org.aysf.feign.AccountFeignClient;
//import org.springframework.cloud.openfeign.FallbackFactory;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Component;
//
///**
// * AccountFeignClient 的降级实现
// * 当 account-service 不可用时触发
// */
//@Slf4j
//@Component
//public class AccountFeignFallback implements FallbackFactory<AccountFeignClient> {
//
//    @Override
//    public AccountFeignClient create(Throwable cause) {
//        return new AccountFeignClient() {
//            @Override
//            public ResponseEntity<?> register(String userId) {
//                log.error("调用 account-service 失败 | userId: {}, 错误: {}", userId, cause.getMessage(), cause);
//                return ResponseEntity.status(500).body("账户服务暂时不可用，请稍后再试");
//            }
//        };
//    }
//}