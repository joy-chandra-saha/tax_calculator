package com.jsbworld.taxcalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;


public class MainActivity extends AppCompatActivity {


//    TextInputEditText input1 , input2, input3, input4, input5;
//    TextView diplaytotal;
//
//     Button buttonx;

    TabLayout tabLayoutx;
    ViewPager2 viewPager2;
    MyPagerAdapter adapter;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


         tabLayoutx = tabLayoutx.findViewById(R.id.tabLayout);
         viewPager2 = viewPager2.findViewById(R.id.viewPager2);


         //adapter set now
        adapter = new MyPagerAdapter(this);
        viewPager2.setAdapter(adapter);




        //tablayout to vewpaser set now

        new TabLayoutMediator(tabLayoutx, viewPager2,
        new TabLayoutMediator.TabConfigurationStrategy(){
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position){
                 switch (position){
                     case 0:
                         tab.setText("Income");
                         break;
                     case 1:
                         tab.setText("Rebate");
                         break;

                     case 2:
                         tab.setText("Tax");
                         break;
                 }

            }


        }).attach();




//       buttonx.setOnClickListener(new View.OnClickListener() {
//           @Override
//           public void onClick(View v) {
//
//               //-----------
//
////             //  try{
////
////
////                   String inp = input1.getText().toString();
////                   String inp2 = input2.getText().toString();
////                   String inp3 = input3.getText().toString();
////                   String inp4 = input4.getText().toString();
////                   String inp5 = input5.getText().toString();
////                   int inputx_1 = inp.isEmpty() ? 0 : Integer.parseInt(inp);
////                   int inputx_2 = inp2.isEmpty() ? 0 : Integer.parseInt(inp2);
////                   int inputx_3 = inp3.isEmpty() ? 0 : Integer.parseInt(inp3);
////                   int inputx_4 = inp4.isEmpty() ? 0 : Integer.parseInt(inp4);
////                   int inputx_5 = inp5.isEmpty() ? 0 : Integer.parseInt(inp5);
////
////                   input1.setText("" + inputx_1 );
////                   input2.setText("" + inputx_2 );
////                   input3.setText("" + inputx_3 );
////                   input4.setText("" + inputx_4 );
////                   input5.setText("" + inputx_5 );
////
////                   int sum = 0;
////                       sum = inputx_1+inputx_2+inputx_3+inputx_4+inputx_5;
////
////
////
////                   diplaytotal.setText(" " + sum);
////
////
//////               }catch (NumberFormatException e){
//////
//////               diplaytotal.setText("Please enter the right degit! ")
//////               }
////
////
////               //--------------------------------------------------------------
////
////
//
//
//           }
//       });









    }


}






