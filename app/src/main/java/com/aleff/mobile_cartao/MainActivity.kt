package com.aleff.mobile_cartao // Seu package name correto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aleff.mobile_cartao.ui.theme.Mobile_cartaoTheme // Importa o tema do seu projeto

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usa o tema gerado para o seu projeto "Mobile_cartao"
            Mobile_cartaoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PortfolioScreen()
                }
            }
        }
    }
}

@Composable
fun PortfolioScreen() {
    // Layout Principal: organiza tudo verticalmente e centraliza na tela
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa a tela inteira
            .background(Color(0xFFF0F0F0)) // Um cinza claro para o fundo
            .padding(16.dp), // Espaçamento nas bordas da tela
        horizontalAlignment = Alignment.CenterHorizontally, // Centraliza os filhos horizontalmente
        verticalArrangement = Arrangement.Center // Centraliza o conteúdo no meio da tela
    ) {

        // Componente de Imagem para o avatar
        Image(
            painter = painterResource(id = R.drawable.boy), // Lembre-se de nomear seu arquivo como 'avatar'
            contentDescription = "Imagem de Perfil",
            modifier = Modifier
                .size(150.dp) // Define o tamanho da imagem
                .clip(CircleShape) // Corta a imagem em formato de círculo
                .border(2.dp, Color.Gray, CircleShape) // Adiciona uma borda cinza
        )

        // Espaçamento vertical entre os elementos
        Spacer(modifier = Modifier.height(16.dp))

        // Componente de Texto para o nome completo
        Text(
            text = "Aleff (Seu Nome Completo)",
            fontSize = 24.sp, // Tamanho da fonte maior
            fontWeight = FontWeight.Bold // Fonte em negrito
        )

        // Espaçamento vertical
        Spacer(modifier = Modifier.height(8.dp))

        // Componente de Texto para o título/curso
        Text(
            text = "Desenvolvedor Mobile em Formação",
            fontSize = 18.sp,
            color = Color.Gray
        )

        // Espaçamento maior antes da seção de contato
        Spacer(modifier = Modifier.height(32.dp))

        // Seção de Contato
        Column(
            horizontalAlignment = Alignment.Start // Alinha o conteúdo da seção à esquerda
        ) {
            ContactRow(
                icon = ImageVector.vectorResource(id = R.drawable.envelope), // Substitua pelo nome real do seu PNG
                text = "aleff.seuemail@exemplo.com",
            )
            Spacer(modifier = Modifier.height(8.dp))
            ContactRow(
                icon = ImageVector.vectorResource(id = R.drawable.whatsapp), // Ícone de telefone padrão
                text = "(84) 99991-6845"
            )
            Spacer(modifier = Modifier.height(8.dp))
            ContactRow(
                icon = ImageVector.vectorResource(id = R.drawable.github), // Exemplo para LinkedIn/GitHub
                text = "GitHub/AleffPaulo"
            )
        }
    }
}

// Componente reutilizável para uma linha de contato (ícone + texto)
@Composable
fun ContactRow(icon: ImageVector, text: String) {
    // Layout de Contato: organiza ícone e texto lado a lado
    Row(
        verticalAlignment = Alignment.CenterVertically, // Alinha o ícone e o texto verticalmente
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Ícone de Contato",
            tint = Color.Gray
        )
        // Espaçamento horizontal entre o ícone e o texto
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 16.sp
        )
    }
}

// Preview para visualização no Android Studio
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Mobile_cartaoTheme {
        PortfolioScreen()
    }
}