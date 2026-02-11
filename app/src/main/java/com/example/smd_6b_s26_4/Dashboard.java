package com.example.smd_6b_s26_4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import java.util.ArrayList;

public class Dashboard extends AppCompatActivity implements ListFrag.OnItemClicked {

    ArrayList<String> details;
    TextView tvDetail;
    FragmentManager manager;
    View detailView, isPortrait;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        manager = getSupportFragmentManager();
        detailView = manager.findFragmentById(R.id.detailfrag).requireView();

        tvDetail = detailView.findViewById(R.id.tvDetail);
        isPortrait = findViewById(R.id.isportrait);

        details = new ArrayList<>();
        details.add("Detail 1");
        details.add("Detail 2");
        details.add("Detail 3");
        details.add("Detail 4");
        details.add("Detail 5");
        details.add("Detail 6");
        details.add("Detail 7");
        tvDetail.setText(details.get(0));


        if(isPortrait != null)
        {
            manager.beginTransaction()
                    .show(manager.findFragmentById(R.id.listfrag))
                    .hide(manager.findFragmentById(R.id.detailfrag))
                    .commit();
        }
        else
        {
            manager.popBackStack();
            manager.beginTransaction()
                    .show(manager.findFragmentById(R.id.listfrag))
                    .show(manager.findFragmentById(R.id.detailfrag))
                    .commit();
        }
    }

    @Override
    public void onItemClick(int index)
    {
        tvDetail.setText(details.get(index));

        if(isPortrait!=null)
        {
            manager.beginTransaction()
                    .hide(manager.findFragmentById(R.id.listfrag))
                    .show(manager.findFragmentById(R.id.detailfrag))
                    .addToBackStack(null)
                    .commit();
        }

    }


}