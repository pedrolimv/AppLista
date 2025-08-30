package br.unisanta.applista.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.applista.R
import br.unisanta.applista.model.Usuario

class UsuarioAdapter(private val usuarios:List<Usuario>):
        RecyclerView.Adapter<UsuarioAdapter.ViewHolder>()
{
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val txvNomeUsuario = itemView.findViewById<TextView>(R.id.txv_nome_usuario)
        val txvEmailUsuario = itemView.findViewById<TextView>(R.id.txv_email_usuario)
        val txvTelefoneUsuario = itemView.findViewById<TextView>(R.id.txv_telefone_usuario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_usuario, parent,false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return usuarios.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val usuario = usuarios[position]
        holder.txvNomeUsuario.text = usuario.nome
        holder.txvEmailUsuario.text = usuario.email
        holder.txvTelefoneUsuario.text = usuario.telefone

    }
}