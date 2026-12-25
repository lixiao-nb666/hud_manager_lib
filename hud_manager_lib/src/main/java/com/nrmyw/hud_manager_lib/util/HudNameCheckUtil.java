package com.nrmyw.hud_manager_lib.util;

import android.text.TextUtils;
import android.util.Log;

import com.newbee.ble_lib.NewBeeBleManager;
import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_manager_lib.HudManager;

public class HudNameCheckUtil {


    private static HudNameCheckUtil hudNameCheckUtil;
    private final String tag="HudNameCheckUtil>>>";
    private String nowUseName;

    private boolean checkAndResetHudDefName=true;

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

    public void setCheckAndResetHudDefName(boolean checkAndResetHudDefName){
        this.checkAndResetHudDefName=checkAndResetHudDefName;
    }

    public boolean getCheckAndResetHudDefName(){
        return checkAndResetHudDefName;
    }

    public void setNowUseName(String nowUseName){
        this.nowUseName=nowUseName;
    }

    public String getNowUseName(){
        return nowUseName;
    }

    private long lastCheckTime;

    public void checkName(){
        if(!checkAndResetHudDefName){
            return;
        }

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
        if(!bleDeviceBean.getBleName().contains("-DATA")){
            resetName();
        }



    }

    public void resetName(){
        if(TextUtils.isEmpty(nowUseName)){
            return;
        }
        Log.i(tag,"checkName>>>>>5:"+nowUseName);
        BleDeviceBean bleDeviceBean=HudManager.getInstance().getBleDevice();
        bleDeviceBean.setBleName(nowUseName);
        NewBeeBleManager.getInstance().setShareBleDevice(bleDeviceBean);
        HudManager.getInstance().getHudEvent().setBleName(nowUseName);
    }

    public void resetName(String resetName){
        if(TextUtils.isEmpty(resetName)){
            return;
        }
        Log.i(tag,"checkName>>>>>6:"+resetName);
        BleDeviceBean bleDeviceBean=HudManager.getInstance().getBleDevice();
        bleDeviceBean.setBleName(resetName);
        NewBeeBleManager.getInstance().setShareBleDevice(bleDeviceBean);
        HudManager.getInstance().getHudEvent().setBleName(resetName);
    }

}
