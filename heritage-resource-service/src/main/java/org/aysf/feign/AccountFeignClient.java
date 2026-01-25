package org.aysf.feign;//// 可保留（但不 @Autowired 使用）
//package org.aysf.feign;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//
//// 注意：这里不再被 Spring 扫描为 Bean（或加 @Component(false)）
//// 仅作接口契约参考
//public interface AccountFeignClient {
//    @PostMapping("/api/accounts/{userId}")
//    ResponseEntity<?> register(@PathVariable("userId") String userId);
//}