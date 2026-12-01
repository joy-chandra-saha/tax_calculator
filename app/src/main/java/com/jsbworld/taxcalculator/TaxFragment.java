
package com.jsbworld.taxcalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

public class TaxFragment extends Fragment {

    TextView taxincome, grosstaxx, taxrebatex, netaftertaxrebate, minimaumtax, taxpayable, nettaxpayable;
    ShareViewmodel viewmodely, viewmodely2;
    
    int taxin , rebate, netaftertax, minimumtaxx, taxpayablex;

    ViewPager2 viewPager2;

    TextToSpeech textToSpeech;
    ImageView soundicon;

    Button buttonback;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_tax_fragment, container, false);

        taxincome = view.findViewById(R.id.taxable_income);
        grosstaxx = view.findViewById(R.id.gross_tax);
        taxrebatex = view.findViewById(R.id.tax_rebate);
        netaftertaxrebate = view.findViewById(R.id.net_tax);
        minimaumtax = view.findViewById(R.id.minimum_tax);
        taxpayable = view.findViewById(R.id.tax_payable);
        nettaxpayable = view.findViewById(R.id.net_payable);
        buttonback = view.findViewById(R.id.buttonbackk);
        viewPager2 = requireActivity().findViewById(R.id.viewPager2);
        soundicon = view.findViewById(R.id.soundicon);
        textToSpeech = new TextToSpeech(requireActivity(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {

            }
        });

        viewmodely = new ViewModelProvider(requireActivity()).get(ShareViewmodel.class);
        viewmodely2 = new ViewModelProvider(requireActivity()).get(ShareViewmodel.class);


        viewmodely.getsum().observe(getViewLifecycleOwner(), value -> {
           if(value != null){
              taxincome.setText(" "+ value);

           }
        });


        
        viewmodely.getsum().observe(getViewLifecycleOwner(), value -> {
                taxin = value;

            updateGrosstax();
        });

        viewmodely2.getRebate().observe(getViewLifecycleOwner(), value ->{
                 rebate = value;
                 updatetaxRebate();
            updatenettaxrebateX();
            Minimumtax();
            Taxpayable();
            Netpayable();
        });




        soundicon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textToSpeech.speak("স্মার্ট বিনিয়োগ করুন, করের বোঝা হালকা করুন, আর নিজের ভবিষ্যৎকে শক্তিশালী করুন।", TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });


        Buttonback();



        return view;


    }




private void updateGrosstax(){
        int gross = grosstax();
        grosstaxx.setText(String.valueOf(gross));
}
private void updatetaxRebate(){
        int taxrebate = taxrevate();
        taxrebatex.setText(String.valueOf(taxrebate));
}

private void updatenettaxrebateX(){
        int netaftertax= nettaxrebate();
        netaftertaxrebate.setText(String.valueOf(netaftertax));
}


private void Minimumtax(){
     minimumtaxx = 5000;
        minimaumtax.setText(String.valueOf(minimumtaxx+ " Area"));
}

private void Taxpayable(){

        taxpayablex = Math.max(netaftertax , minimumtaxx);

    taxpayable.setText(String.valueOf(taxpayablex));

}


private void Netpayable(){
        nettaxpayable.setText(String.valueOf(taxpayablex));
}



    
    public int grosstax(){
        int grosstax;
        if(taxin <= 350000){
            grosstax = (350000 * 0);
        } else if (taxin <= 450000) {
            grosstax = (int) (0+(taxin-350000)*0.05);
        }else if(taxin <= 750000){
            grosstax = (int) (0+5000+(taxin-450000)*0.1);
        }else if(taxin <=1150000){
            grosstax = (int) (0+5000+30000+(taxin - 750000)*0.15);
        }else if(taxin <= 1650000){
            grosstax = (int)(0+5000+30000+60000+(taxin - 1150000)*0.2);
        }else {
            grosstax = (int)(0+5000+30000+60000+100000+(taxin-1650000)*0.25);
        }


        return grosstax;
    }


    public   int taxrevate(){

        // taxable income এর 20% limit বের করা
        int TaxrebateC = (int) (taxin*0.2);

        // actual investment (rebate) আর limit এর মধ্যে ছোটটা নেওয়া
        int eligiableinvestment = Math.min(rebate , TaxrebateC);

        // eligible investment এর উপর 15% হিসাব করা
        int Rebate = (int) (eligiableinvestment*0.15);

        // return করবে শুধু rebate amount
        return Rebate;
    }


    private int nettaxrebate(){
        int grosstaxx = grosstax();
        int taxrevate = taxrevate();
        int nettaxrebateX = grosstaxx - taxrevate;
        return nettaxrebateX;
    }

    private void Buttonback(){


        buttonback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(viewPager2!=null){
                    viewPager2.setCurrentItem(1,true);
                }else {
                    Toast.makeText(requireActivity(), "Viewpager is not founded!" , Toast.LENGTH_SHORT).show();
                }
            }
        });


    }






    
    
}



