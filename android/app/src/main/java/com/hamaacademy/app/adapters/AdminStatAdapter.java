package com.hamaacademy.app.adapters;
import android.view.*; import android.widget.TextView; import androidx.annotation.NonNull; import androidx.recyclerview.widget.RecyclerView; import com.hamaacademy.app.R; import java.util.List;
public class AdminStatAdapter extends RecyclerView.Adapter<AdminStatAdapter.Holder> {
 public static class Item { public final String title,value,subtitle; public Item(String t,String v,String s){title=t;value=v;subtitle=s;} }
 private final List<Item> items; public AdminStatAdapter(List<Item> items){this.items=items;}
 @NonNull public Holder onCreateViewHolder(@NonNull ViewGroup p,int t){return new Holder(LayoutInflater.from(p.getContext()).inflate(R.layout.course_list_item,p,false));}
 public void onBindViewHolder(@NonNull Holder h,int i){Item x=items.get(i);h.title.setText(x.title+": "+x.value);h.subtitle.setText(x.subtitle);}
 public int getItemCount(){return items.size();}
 static class Holder extends RecyclerView.ViewHolder{TextView title,subtitle;Holder(View v){super(v);title=v.findViewById(R.id.course_title);subtitle=v.findViewById(R.id.course_instructor);}}
}
