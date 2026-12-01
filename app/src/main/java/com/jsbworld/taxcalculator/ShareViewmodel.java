package com.jsbworld.taxcalculator;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ShareViewmodel extends ViewModel {
    private final MutableLiveData<Integer> sum = new MutableLiveData<>();
    private final MutableLiveData<Integer> rebate = new MutableLiveData<>();

    public void setsum(int value){

        sum.setValue(value);
    }


    public LiveData<Integer> getsum(){
        return sum;
    }




    public void setRebate(int value){

        rebate.setValue(value);
    }




    public LiveData<Integer> getRebate(){
        return rebate;
    }








}
