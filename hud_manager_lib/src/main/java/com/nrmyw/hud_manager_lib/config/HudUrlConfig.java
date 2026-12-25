package com.nrmyw.hud_manager_lib.config;

import android.text.TextUtils;

import com.nrmyw.hud_manager_lib.util.HudNameCheckUtil;

public class HudUrlConfig {


    public static String getHudT700UpdateUrl(boolean isDebug){
        if(isDebug){
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hut_700_gui_3_debug";
        }else {
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hut_700_gui_3";
        }
    }

    public static String getHudT900UpdateUrl(boolean isDebug){

        if(TextUtils.isEmpty(HudNameCheckUtil.getInstance().getNowUseName())){

            if(isDebug){
                return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3_debug";
            }else {
                return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3";
            }
        }else {
            if(HudNameConfig.h5000Name.equals(HudNameCheckUtil.getInstance().getNowUseName())){
                return getHudH5000UpdateUrl(isDebug);
            }else if(HudNameConfig.t850Name.equals(HudNameCheckUtil.getInstance().getNowUseName())){
                return getHudT850UpdateUrl(isDebug);
            }else {
                if(isDebug){
                    return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3_debug";
                }else {
                    return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3";
                }
            }
        }





    }

    public static String getHudT850UpdateUrl(boolean isDebug){
        if(isDebug){
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3_debug";
        }else {
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_850_gui_3";
        }
    }

    public static String getHudH5000UpdateUrl(boolean isDebug){

        if(isDebug){
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_h5000_gui_3_debug";
        }else {
            return "https://hud-map.oss-cn-hongkong.aliyuncs.com/update/hud_h5000_gui_3";
        }






    }
}
