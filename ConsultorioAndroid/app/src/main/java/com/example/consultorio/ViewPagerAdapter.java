package com.example.consultorio;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) { super(fragmentActivity); }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new Registrar();
            case 1: return new DoctorFragment();
            case 2: return new ConsultaFragment();
            default: return new Registrar();
        }
    }

    @Override
    public int getItemCount() { return 3; }
}
