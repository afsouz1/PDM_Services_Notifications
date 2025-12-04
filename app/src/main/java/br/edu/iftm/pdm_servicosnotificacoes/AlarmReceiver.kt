package br.edu.iftm.pdm_servicosnotificacoes

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
// 1. Construir a Notificação (Contexto vem do argumento)
        val builder = NotificationCompat.Builder(context, "canal_aula_01")

            .setSmallIcon(R.drawable.ic_notification) // Requer import do seu pacote R
            .setContentTitle("Agendamento!")
            .setContentText("Seu alarme disparou com sucesso.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

// 2. Checagem de Permissão OBRIGATÓRIA (Mesmo no Receiver)
        if (ActivityCompat.checkSelfPermission(

                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {

// 3. Exibir
            NotificationManagerCompat.from(context).notify(2, builder.build())
        }
    }
}