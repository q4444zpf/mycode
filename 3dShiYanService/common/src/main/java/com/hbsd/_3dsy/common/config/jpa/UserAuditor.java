//package com.hbsd.nybz.common.config.jpa;
//
//import com.hbsd.nybz.sys.entity.User;
//import com.hbsd.nybz.sys.service.UserService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.domain.AuditorAware;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Optional;
//
///**
// * 审计记录创建或修改用户
// * @author Exrickx
// */
//@Configuration
//@Slf4j
//public class UserAuditor implements AuditorAware<String> {
//
//    @Autowired
//    private UserService userService;
//
////    @Override
////    public Optional<String> getCurrentAuditor() {
////        UserDetails user;
////        try {
////            user = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//            User model= userService.findByUsername(user.getUsername());
////            if(model!=null) {
////                return Optional.ofNullable(model.getId());
////            }
////            return Optional.empty();
////        }catch (Exception e){
////            return Optional.empty();
////        }
////    }
//}
