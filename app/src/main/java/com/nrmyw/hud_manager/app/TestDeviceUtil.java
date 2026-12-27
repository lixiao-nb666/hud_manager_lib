package com.nrmyw.hud_manager.app;

import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_manager_lib.type.HudDevice;

import java.util.ArrayList;
import java.util.List;

public class TestDeviceUtil {

    public static List<BleDeviceBean> getT850TestList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850_TEST.getBleDevice());
        typeList.add(HudDevice.T900.getBleDevice());
        return typeList;
    }



    public static List<BleDeviceBean> getT850NewList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850_NEW.getBleDevice());

        return typeList;
    }

    public static List<BleDeviceBean> getH5000TestList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.H5000_TEST.getBleDevice());
        typeList.add(HudDevice.T900.getBleDevice());
        return typeList;
    }

    public static List<BleDeviceBean> getT900List(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T900.getBleDevice());

        return typeList;
    }
}
