package id.premiumhub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090D18)
private val Panel = Color(0xFF151D30)
private val Accent = Color(0xFF8B7CFF)
private val Muted = Color(0xFF9BA8C2)

data class Product(val name: String, val category: String, val price: Int, val icon: String, val note: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PremiumHubApp() }
    }
}

@Composable
fun PremiumHubApp() {
    val products = remember {
        mutableStateListOf(
            Product("YouTube Premium", "Video & Musik", 59000, "▶", "Langganan melalui kanal resmi"),
            Product("CapCut Pro", "Kreativitas", 45000, "✂", "Aktivasi mengikuti ketentuan penyedia"),
            Product("Spotify Premium", "Video & Musik", 55000, "♫", "Paket resmi"),
            Product("Canva Pro", "Kreativitas", 49000, "✦", "Paket resmi"),
            Product("Netflix", "Hiburan", 65000, "▣", "Paket resmi"),
            Product("ChatGPT", "Produktivitas", 0, "✧", "Pilih paket resmi yang tersedia"),
            Product("Telegram Premium", "Produktivitas", 39000, "➤", "Paket resmi")
        )
    }
    var admin by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<Product?>(null) }
    var search by remember { mutableStateOf("") }
    var tab by remember { mutableStateOf("Beranda") }
    var cartCount by remember { mutableIntStateOf(0) }
    var notice by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Accent, background = Ink, surface = Panel,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("PREMIUM", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Text("H U B  •  DIGITAL STORE", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.clickable { admin = !admin }) {
                        Row(Modifier.padding(horizontal = 12.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(if (admin) Icons.Default.AdminPanelSettings else Icons.Default.Person, null, tint = Accent)
                            Spacer(Modifier.width(6.dp))
                            Text(if (admin) "ADMIN" else "PELANGGAN", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                if (selected != null) {
                    ProductDetail(selected!!, onBack = { selected = null }, onOrder = {
                        cartCount++
                        notice = "Pesanan ${selected!!.name} ditambahkan. Status: menunggu proses."
                        selected = null
                    })
                } else if (admin) {
                    AdminScreen(products, onNotice = { notice = it })
                } else {
                    Column(Modifier.weight(1f)) {
                        Surface(
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                            shape = RoundedCornerShape(24.dp), color = Panel
                        ) {
                            Column(Modifier.padding(20.dp)) {
                                Text("SEMUA PREMIUM,", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text("Satu tempat.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                                Text("Temukan layanan digital favoritmu.", color = Muted, fontSize = 13.sp)
                                Spacer(Modifier.height(14.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Verified, null, tint = Accent, modifier = Modifier.size(17.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Katalog dan pemesanan digital", color = Color.White, fontSize = 11.sp)
                                }
                            }
                        }
                        OutlinedTextField(
                            value = search, onValueChange = { search = it },
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                            placeholder = { Text("Cari aplikasi premium...") },
                            leadingIcon = { Icon(Icons.Default.Search, null) },
                            singleLine = true, shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Accent, unfocusedBorderColor = Panel,
                                focusedTextColor = Color.White, unfocusedTextColor = Color.White
                            )
                        )
                        Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Katalog populer", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.weight(1f))
                            Text("${products.size} produk", color = Muted, fontSize = 11.sp)
                        }
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(products.filter { it.name.contains(search, true) || it.category.contains(search, true) }) { product ->
                                ProductCard(product) { selected = product }
                            }
                        }
                    }
                    NavigationBar(containerColor = Panel) {
                        NavigationBarItem(selected = tab == "Beranda", onClick = { tab = "Beranda" }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Beranda") })
                        NavigationBarItem(selected = tab == "Pesanan", onClick = { tab = "Pesanan"; notice = "Jumlah item dalam keranjang: $cartCount" }, icon = { Icon(Icons.Default.ReceiptLong, null) }, label = { Text("Pesanan") })
                        NavigationBarItem(selected = tab == "Profil", onClick = { tab = "Profil"; notice = "Mode demo PREMIUM HUB" }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profil") })
                    }
                }
            }
            if (notice.isNotBlank()) {
                AlertDialog(
                    onDismissRequest = { notice = "" },
                    confirmButton = { TextButton(onClick = { notice = "" }) { Text("Tutup") } },
                    title = { Text("PREMIUM HUB") }, text = { Text(notice) },
                    containerColor = Panel, titleContentColor = Color.White, textContentColor = Muted
                )
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        color = Panel, shape = RoundedCornerShape(18.dp)
    ) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Color(0xFF252B48), shape = RoundedCornerShape(14.dp), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Text(product.icon, color = Accent, fontSize = 23.sp, fontWeight = FontWeight.Bold) }
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f)) {
                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(product.category, color = Muted, fontSize = 11.sp)
                Text(if (product.price == 0) "Paket sesuai ketersediaan" else "Mulai Rp ${"%,d".format(product.price)}", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
fun ProductDetail(product: Product, onBack: () -> Unit, onOrder: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null); Text("Kembali") }
        Spacer(Modifier.height(24.dp))
        Text(product.icon, color = Accent, fontSize = 54.sp)
        Text(product.name, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Text(product.category, color = Muted)
        Spacer(Modifier.height(18.dp))
        Text(product.note, color = Muted)
        Spacer(Modifier.height(18.dp))
        Text(if (product.price == 0) "Harga mengikuti paket resmi yang tersedia" else "Harga mulai Rp ${"%,d".format(product.price)}", color = Accent, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onOrder, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
            Text("Tambah ke pesanan")
        }
        Spacer(Modifier.height(10.dp))
        Text("Harga dan ketersediaan pada katalog ini adalah data demo. Penjualan dan aktivasi hanya berjalan setelah kanal resmi serta pembayaran dikonfigurasi.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun AdminScreen(products: MutableList<Product>, onNotice: (String) -> Unit) {
    var newName by remember { mutableStateOf("") }
    var newPrice by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Text("ADMIN DASHBOARD", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text("Ringkasan toko", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
        Text("Akses dashboard internal gratis untuk admin.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("Produk", products.size.toString(), Modifier.weight(1f))
            StatCard("Pesanan", "0", Modifier.weight(1f))
            StatCard("Pendapatan", "Rp 0", Modifier.weight(1f))
        }
        Spacer(Modifier.height(22.dp))
        Text("Tambah produk katalog", fontWeight = FontWeight.Bold)
        OutlinedTextField(newName, { newName = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Nama produk") }, singleLine = true)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(newPrice, { newPrice = it.filter(Char::isDigit) }, modifier = Modifier.fillMaxWidth(), label = { Text("Harga (Rupiah)") }, singleLine = true)
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            val price = newPrice.toIntOrNull()
            if (newName.isBlank() || price == null) onNotice("Isi nama produk dan harga angka.")
            else {
                products.add(Product(newName.trim(), "Produk admin", price, "✦", "Produk ditambahkan oleh admin"))
                newName = ""; newPrice = ""
                onNotice("Produk berhasil ditambahkan ke katalog demo.")
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("Tambah produk") }
        Spacer(Modifier.height(18.dp))
        Text("Produk terdaftar", fontWeight = FontWeight.Bold)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(products) { p ->
                Surface(color = Panel, shape = RoundedCornerShape(12.dp)) {
                    Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(p.name, fontWeight = FontWeight.SemiBold)
                            Text("Rp ${"%,d".format(p.price)}", color = Muted, fontSize = 11.sp)
                        }
                        IconButton(onClick = { products.remove(p); onNotice("${p.name} dihapus dari katalog demo.") }) {
                            Icon(Icons.Default.Delete, null, tint = Color(0xFFFF7A87))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(modifier, color = Panel, shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text(label, color = Muted, fontSize = 10.sp)
            Text(value, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
    }
}
