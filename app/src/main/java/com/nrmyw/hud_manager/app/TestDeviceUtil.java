package com.nrmyw.hud_manager.app;

import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_manager_lib.type.HudDevice;

import java.util.ArrayList;
import java.util.List;

public class TestDeviceUtil {

    public static List<BleDeviceBean> getT850List(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850.getBleDevice());

        return typeList;
    }

    public static List<BleDeviceBean> getT900List(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T900.getBleDevice());

        return typeList;
    }
}
