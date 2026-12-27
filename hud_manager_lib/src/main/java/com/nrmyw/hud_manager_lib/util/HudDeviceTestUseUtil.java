package com.nrmyw.hud_manager_lib.util;

import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_manager_lib.type.HudDevice;

import java.util.ArrayList;
import java.util.List;

public class HudDeviceTestUseUtil {


    public static List<BleDeviceBean> getT850TestList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850_TEST.getBleDevice());

        return typeList;
    }

    public static List<BleDeviceBean> getH5000TestList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.H5000_TEST.getBleDevice());

        return typeList;
    }

    public static List<BleDeviceBean> getT850AndH5000TestList(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850_TEST.getBleDevice());
        typeList.add(HudDevice.H5000_TEST.getBleDevice());
        return typeList;
    }


    public static List<BleDeviceBean> getT850AndH5000AndT900List(){
        List<BleDeviceBean> typeList=new ArrayList<>();
        typeList.add(HudDevice.T850_TEST.getBleDevice());
        typeList.add(HudDevice.H5000_TEST.getBleDevice());
        typeList.add(HudDevice.T900_TEST.getBleDevice());

        return typeList;
    }
}
