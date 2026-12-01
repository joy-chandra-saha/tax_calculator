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


import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

public class RebateFragment extends Fragment {



    View input1;
    View input2;
    View input3;
    View input4;
    View input5;
    TextView diplaytotal;

    Button buttonx , buttonback;

    ViewPager2 viewPager2;

    ShareViewmodel viewmodel;

    int sum = 0;



    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {


        View view = inflater.inflate(R.layout.activity_rebate_fragment, container, false);


        input1 = view.findViewById(R.id.input1);
        input2 = view.findViewById(R.id.input2);
        input3 = view.findViewById(R.id.input3);
        input4 = view.findViewById(R.id.input4);
        input5 = view.findViewById(R.id.input5);

        diplaytotal = view.findViewById(R.id.Displaytotal);

        buttonx = view.findViewById(R.id.buttonnext_rebate);
        buttonback = view.findViewById(R.id.backto_back);
        viewPager2 = requireActivity().findViewById(R.id.viewPager2);

        viewmodel = new ViewModelProvider(requireActivity()).get(ShareViewmodel.class);

        setupTextWatcher();

        buttonx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(viewPager2 != null){
                    viewPager2.setCurrentItem(2 , true);
                }else {
                    Toast.makeText(requireActivity() , "Viewpager is not found!" , Toast.LENGTH_SHORT).show();
                }



            }
        });


        buttonback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(viewPager2 != null){
                    viewPager2.setCurrentItem(0 , true);
                }else {
                    Toast.makeText(requireActivity() , "Viewpager is not found!" , Toast.LENGTH_SHORT).show();
                }


            }
        });






        return view;

    }


        // TextWatcher------------>
        private void setupTextWatcher () {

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

            input1.addTextChangedListener(watcher);
            input2.addTextChangedListener(watcher);
            input3.addTextChangedListener(watcher);
            input4.addTextChangedListener(watcher);
            input5.addTextChangedListener(watcher);

        }


        //Calculate------------------>
        public void calculatSum () {


            String inp = input1.getText().toString();
            String inp2 = input2.getText().toString();
            String inp3 = input3.getText().toString();
            String inp4 = input4.getText().toString();
            String inp5 = input5.getText().toString();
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

            sum = inputx_1 + inputx_2 + inputx_3 + inputx_4 + inputx_5;
            diplaytotal.setText(" " + sum);
            viewmodel.setRebate(sum);
        }


    }