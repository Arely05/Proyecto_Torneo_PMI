package adaptadores;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.torneo.R;

import Pojo.Global.info;

public class adaptadoreseliminar extends RecyclerView.Adapter<adaptadoreseliminar.Miactividad2>{
    public Context context;


    @NonNull
    @Override
    public adaptadoreseliminar.Miactividad2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull Miactividad2 mbajas, int i) {
        final int pos=i;
        mbajas.hola.setText(info.listabajas.get(i).getNombreEquipo());
        mbajas.checame.setChecked(false);
        mbajas.checame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        {
            if (((CheckBox)view).isChecked())
                info.listabajas.add(info.lista.get(pos));
            else info.lista.remove(info.lista.get(pos));
        }

        });

    @Override
    public int getItemCount() {
        return 0;
    }

    public class Miactividad2 extends RecyclerView.ViewHolder{
        TextView hola;
        CheckBox checame;
        CardView caratula;
        public Miactividad2(@NonNull View itemView) {

            super(itemView);
            hola=itemView.findViewById(R.id.texto);
            checame=itemView.findViewById(R.id.cajita);
            caratula=itemView.findViewById(R.id.carta);


        }
    }
}
