package android.fabio.appfitness2025kotlin

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvMain:RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val mainItems = mutableListOf<MainItem>()
        mainItems.add(
            MainItem(
                id = 1,
                drawableId = R.drawable.logo1,
                textStringId = R.string.label_imc,
                color = Color.GREEN
            )
        )
        mainItems.add(
            MainItem(
                id = 2,
                drawableId = R.drawable.logo1,
                textStringId = R.string.label_tmb,
                color = Color.GREEN
            )
        )
        val mainItem = mutableListOf<MainItem>()
        val adapter = MainAdapter(mainItems)
        rvMain = findViewById(R.id.rv_main)
        rvMain.adapter = adapter
        rvMain.layoutManager = LinearLayoutManager(this)

        // classe para administrar a recyclerview e suas celulas que sao os layouts de itens
        // Adapter -> vai adaptar os dados para o seu layout
    }

    private inner class MainAdapter(private val mainItems:List<MainItem> ):RecyclerView.Adapter<MainViewHolder>(){
        //1 - qual eh o layout especifico da celula (item) que estamos trabalhando
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainViewHolder {
            val view = layoutInflater.inflate(R.layout.main_item, parent, false)
            return MainViewHolder(view)
        }

        //2 - disparado toda vez que houver uma rolagem na tela e for necessario trocar o conteudo da celula
        override fun getItemCount(): Int {
           // return 10
            return mainItems.size
        }

        //3 - retorna o numero de itens do recyclerview
        override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
            val currentItem = mainItems[position]
            holder.bind(currentItem)
        }
    }

    // essa eh a classe da celula em si, de cada elemento do layout
    private inner class MainViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        fun bind(item: MainItem){
            val buttomTest:Button = itemView.findViewById(R.id.btn_item)
            buttomTest.setText(item.textStringId)
        }
    }
}