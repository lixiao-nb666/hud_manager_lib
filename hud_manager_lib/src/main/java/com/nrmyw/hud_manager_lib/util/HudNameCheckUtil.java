package com.nrmyw.hud_manager_lib.util;

import android.text.TextUtils;
import android.util.Log;

import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_manager_lib.HudManager;

public class HudNameCheckUtil {


    private static HudNameCheckUtil hudNameCheckUtil;
    private final String tag="HudNameCheckUtil>>>";
    private String nowUseName;


    private HudNameCheckUtil(){

    }

    public static HudNameCheckUtil getInstance(){
        if(null==hudNameCheckUtil){
            synchronized (HudNameCheckUtil.class){
                if(null==hudNameCheckUtil){
                    hudNameCheckUtil=new HudNameCheckUtil();
                }
            }
        }
        return hudNameCheckUtil;
    }

    public void setNowUseName(String nowUseName){
        this.nowUseName=nowUseName;
    }

    public String getNowUseName(){
        return nowUseName;
    }

    private long lastCheckTime;

    public void checkName(){
        if(TextUtils.isEmpty(nowUseName)){
            return;
        }
        Log.i(tag,"checkName>>>>>1");
        if(!HudManager.getInstance().deviceIsConnected()){
            return;
        }
        Log.i(tag,"checkName>>>>>2");
        long nowTime=System.currentTimeMillis();
        if(nowTime-lastCheckTime<60*1000){
            return;
        }
        Log.i(tag,"checkName>>>>>3");
        lastCheckTime=nowTime;
        BleDeviceBean bleDeviceBean=HudManager.getInstance().getBleDevice();
        if(null==bleDeviceBean||TextUtils.isEmpty(bleDeviceBean.getBleName())){
            return;
        }
        Log.i(tag,"checkName>>>>>4");
        if(!bleDeviceBean.getBleName().contains("-")){
            resetName();
        }



    }

    public void resetName(){
        if(TextUtils.isEmpty(nowUseName)){
            return;
        }
        Log.i(tag,"checkName>>>>>5:"+nowUseName);
        HudManager.getInstance().getHudEvent().setBleName(nowUseName);

    }

}
