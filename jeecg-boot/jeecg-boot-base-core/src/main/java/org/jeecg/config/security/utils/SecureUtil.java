package org.jeecg.config.security.utils;

import com.alibaba.fastjson2.JSONObject;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.common.util.SpringContextUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 认证信息工具类
 * @author EightMonth
 * @date 2024/1/10 17:03
 */
public class SecureUtil {

    /**
     * 通过当前认证信息获取用户信息
     * @return
     */
    public static LoginUser currentUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null) {
                return null;
            }

            Object principal = authentication.getPrincipal();

            // 如果 principal 是 LoginUser 对象，直接返回
            if (principal instanceof LoginUser) {
                return (LoginUser) principal;
            }

            // 如果 principal 是字符串（可能是用户名），尝试解析为 JSON
            if (principal instanceof String) {
                String principalStr = (String) principal;
                // 判断是否是 JSON 格式（以 { 开头）
                if (principalStr.startsWith("{")) {
                    try {
                        return JSONObject.parseObject(principalStr, LoginUser.class);
                    } catch (Exception e) {
                        // JSON 解析失败，返回 null
                        return null;
                    }
                }
            }

            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
