package com.example.mobileapplication_teachingmedia_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class MemberAdapter extends BaseAdapter {
    private final Context context;
    private final List<Member> members;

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

        ImageView memberImage = convertView.findViewById(R.id.memberImage);
        TextView memberName = convertView.findViewById(R.id.memberName);

        Member member = members.get(position);
        memberImage.setImageResource(member.getImageResId());
        memberName.setText(member.getName());

        return convertView;
    }

}


