package com.example.mobileapplication_teachingmedia_project;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class TeamFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // ใช้ inflater เพื่อโหลด layout
        View rootView = inflater.inflate(R.layout.fragment_team, container, false);

        // หา ListView จาก layout
        ListView listView = rootView.findViewById(R.id.listViewMembers);

        // สร้างรายการสมาชิก
        List<Member> members = new ArrayList<>();
        members.add(new Member("6506021621047\nนาย ศุภกิตติ์ ศรีวิลัย", R.drawable.ic_launcher_foreground));
        members.add(new Member("6506021621012\nนายประติมากร ทิพย์ปัญญา", R.drawable.ic_launcher_foreground));
        members.add(new Member("6506021602164\nนายอังกูร เพียรแก้ว", R.drawable.ic_launcher_foreground));

        // สร้าง adapter และตั้งค่าให้กับ ListView
        MemberAdapter adapter = new MemberAdapter(getContext(), members);
        listView.setAdapter(adapter);

        return rootView;
    }

    // คลาส Member สำหรับเก็บข้อมูลสมาชิก
    public static class Member {
        String name;
        int imageResId;

        public Member(String name, int imageResId) {
            this.name = name;
            this.imageResId = imageResId;
        }

        public String getName() {
            return name;
        }

        public int getImageResId() {
            return imageResId;
        }
    }

    // Custom Adapter สำหรับ ListView
    public static class MemberAdapter extends BaseAdapter {

        private Context context;
        private List<Member> members;

        public MemberAdapter(Context context, List<Member> members) {
            this.context = context;
            this.members = members;
        }

        @Override
        public int getCount() {
            return members.size();
        }

        @Override
        public Object getItem(int position) {
            return members.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(context).inflate(R.layout.customlist_layout, parent, false);
            }

            Member member = members.get(position);

            // หา TextView และตั้งค่าให้กับชื่อสมาชิก
            TextView nameTextView = convertView.findViewById(R.id.memberName);
            nameTextView.setText(member.getName());

            // หา ImageView และตั้งค่าให้กับภาพของสมาชิก
            ImageView imageView = convertView.findViewById(R.id.memberImage);
            imageView.setImageResource(member.getImageResId());

            return convertView;
        }
    }
}
