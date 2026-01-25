package org.aysf.config;//package org.aysf.config;
//
//import feign.Retryer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class FeignConfig {
//
//    /**
//     * 自定义 Feign 重试策略
//     * @return Retryer 实例
//     */
//    @Bean
//    public Retryer feignRetryer() {
//        // 参数：初始间隔(ms), 最大重试时间(ms), 最大重试次数
//        return new Retryer.Default(100, 1000, 3);
//    }
//}