package com.jsbworld.taxcalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

public class IncomeFragment extends Fragment {


    View input1;
    View input2;
    View input3;
    View input4;
    View input5;
    TextView diplaytotal;

    Button buttonx;

    ViewPager2 viewPager2;

    int sum;

    ShareViewmodel viewmodelx;


    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater , ViewGroup container, Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View view = inflater.inflate(R.layout.activity_income_fragment, container, false);


        input1 = view.findViewById(R.id.input1);
        input2 = view.findViewById(R.id.input2);
        input3 = view.findViewById(R.id.input3);
        input4 = view.findViewById(R.id.input4);
        input5 = view.findViewById(R.id.input5);

        diplaytotal = view.findViewById(R.id.Displaytotal);

        buttonx = view.findViewById(R.id.buttonnext_income);
        viewPager2 = requireActivity().findViewById(R.id.viewPager2);
        viewmodelx = new ViewModelProvider(requireActivity()).get(ShareViewmodel.class);

        setupTextWatcher();


        buttonfun();

        return view;


    }



    //button-----
    private  void buttonfun(){
        buttonx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(viewPager2 != null){
                    viewPager2.setCurrentItem( 1 , true);
                }else
                    Toast.makeText(requireActivity(), "Viewpager is not found!", Toast.LENGTH_SHORT).show();




//                Fragment rebateFragment = new RebateFragment();
//                getParentFragmentManager()
//                        .beginTransaction()
//                        .replace(R.id.fragment_container, rebateFragment)
//                        .addToBackStack(null)
//                        .commit();

            }

        });
    }


    // TextWatcher------------>
    private void setupTextWatcher(){

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatSum();

            }
        };

        input1.setOnKeyListener((View.OnKeyListener) watcher);
        input2.setOnKeyListener((View.OnKeyListener) watcher);
        input3.setOnKeyListener((View.OnKeyListener) watcher);
        input4.setOnKeyListener((View.OnKeyListener) watcher);
        input5.setOnKeyListener((View.OnKeyListener) watcher);

    }





    //Calculate------------------>
    private void calculatSum(){


        String inp = String.valueOf(input1.getTextDirection());
        String inp2 = String.valueOf(input2.getTextDirection());
        String inp3 = String.valueOf(input3.getTextDirection());
        String inp4 = String.valueOf(input4.getTextDirection());
        String inp5 = String.valueOf(input5.getTextDirection());
        int inputx_1 = inp.isEmpty() ? 0 : Integer.parseInt(inp);
        int inputx_2 = inp2.isEmpty() ? 0 : Integer.parseInt(inp2);
        int inputx_3 = inp3.isEmpty() ? 0 : Integer.parseInt(inp3);
        int inputx_4 = inp4.isEmpty() ? 0 : Integer.parseInt(inp4);
        int inputx_5 = inp5.isEmpty() ? 0 : Integer.parseInt(inp5);

//        input1.setText("" + inputx_1 );
//        input2.setText("" + inputx_2 );
//        input3.setText("" + inputx_3 );
//        input4.setText("" + inputx_4 );
//        input5.setText("" + inputx_5 );


        sum = inputx_1+inputx_2+inputx_3+inputx_4+inputx_5;



        diplaytotal.setText(" " + sum);
        viewmodelx.setsum(sum);

    }



}