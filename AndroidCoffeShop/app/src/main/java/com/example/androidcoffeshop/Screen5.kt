package com.example.androidcoffeshop

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.androidcoffeshop.ui.theme.C1
import com.example.androidcoffeshop.ui.theme.C4
import com.example.androidcoffeshop.ui.theme.C5


@Composable
fun Screen5(
    productsViewModel: ProductsViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    navToScreen2: () -> Unit
) {
    val products by productsViewModel.products.observeAsState(initial = emptyList())
    val cart by cartViewModel.cart.observeAsState(initial = emptyList())
    LaunchedEffect(Unit) {
        if (products.isEmpty()) {
            productsViewModel.getProducts()
        }
    }

    LaunchedEffect(Unit) {
        if (cart.isEmpty()) {
            cartViewModel.getCart()
        }
    }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        /*TOP SECTION PART*/
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 163.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navToScreen2() }) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Go Back")
            }
            Text(
                text = "Order", fontSize = 20.sp, fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        /* DELIVER OR PICK UP */
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.background(Color(0xFFE0E0E0), shape = RoundedCornerShape(12.dp))
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            C1, shape = RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp)
                        )
                        .padding(vertical = 12.dp), contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Deliver", color = Color.White, fontSize = 16.sp
                    )
                }

                // Pick Up Option
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            Color(0xFFEDEDED),
                            shape = RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp)
                        )
                        .padding(vertical = 12.dp), contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Pick Up", color = Color.Black, fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        /*DELIVERY ADDRESS SECTION*/
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 36.dp)
        ) {
            Text(
                text = "Delivery address",
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Jl. Kpg Sutoyo",
                fontSize = 14.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Kpg. Sutoyo No. 620, Bilzen, Tanjungbalai",
                fontSize = 12.sp,
                color = Color(0xFFA2A2A2),
                fontWeight = FontWeight.Normal
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 86.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Edit Address Button
                Row(
                    modifier = Modifier
                        .border(
                            1.dp, Color(0xFFA2A2A2), shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Address Icon",
                        tint = Color(0xFFA2A2A2),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(
                        text = "Edit Address", color = Color.Black, fontSize = 12.sp
                    )
                }

                // Add Note Button
                Row(
                    modifier = Modifier
                        .border(
                            1.dp, Color(0xFFA2A2A2), shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = "Add Note Icon",
                        tint = Color(0xFFA2A2A2),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(
                        text = "Add Note", color = Color.Black, fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Divider(
            color = C4,
            thickness = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        /*COUNT SECTION */
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 24.dp)
//        ) {
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color(0xFFF5F5F5), shape = RoundedCornerShape(8.dp))
//                    .padding(vertical = 8.dp),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                Row(
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.im6),
//                        contentDescription = "Coffee",
//                        modifier = Modifier.size(40.dp)
//                    )
//                    Spacer(modifier = Modifier.width(16.dp))
//                    Column {
//                        Text(
//                            text = "Caffe Mocha",
//                            fontSize = 16.sp,
//                            color = Color.Black,
//                            fontWeight = FontWeight.Bold
//                        )
//                        Spacer(modifier = Modifier.height(4.dp))
//                        Text(
//                            text = "Deep Foam", fontSize = 12.sp, color = Color(0xFF757575)
//                        )
//                    }
//                }
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                    horizontalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .size(24.dp)
//                            .background(Color(0xFFE0E0E0), shape = RoundedCornerShape(4.dp)),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Icon(
//                            imageVector = Icons.Default.ArrowBack,
//                            contentDescription = "Plus",
//                            tint = Color(0xFF757575),
//                            modifier = Modifier.size(16.dp)
//                        )
//                    }
//                    Text(
//                        text = "1",
//                        fontSize = 14.sp,
//                        color = Color.Black
//                    )
//                    Box(
//                        modifier = Modifier
//                            .size(24.dp)
//                            .background(Color(0xFFE0E0E0), shape = RoundedCornerShape(4.dp)),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Icon(
//                            imageVector = Icons.Default.ArrowForward,
//                            contentDescription = "Plus",
//                            tint = Color(0xFF757575),
//                            modifier = Modifier.size(16.dp)
//                        )
//                    }
//                }
//            }
//        }
//        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(.31f)
                .background(Color(0xFFF5F5F5)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Top Bar Section ---


            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(1),
                    modifier = Modifier.height(140.dp), // Increased height for better display
                    contentPadding = PaddingValues(8.dp)
                ) {
                    cart.forEach { it ->
                        item() {
                            val p = productsViewModel.getProd(it.product)
                            Box(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color.White)
                                    .size(327.dp, 54.dp)
                            ) {
                                Row {
                                    AsyncImage(
                                        model = p?.image,
                                        contentDescription = "Caffe Mocha",
                                        modifier = Modifier
                                            .fillMaxWidth(.4f)
                                            .padding(horizontal = 24.dp)
                                            .height(200.dp)
                                            .size(20.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(Color.Gray),
                                        contentScale = ContentScale.Crop
                                    )
                                    Column {
                                        p?.name?.let { it1 -> Text(text = it1) }
//                                        p?.including?.let { it1 -> Text(text = it1) }
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            cartViewModel.addCount(
                                                it.id,
                                                it.count
                                            )
                                        }) {
                                            Icon(
                                                imageVector = Icons.Default.ArrowBack,
                                                contentDescription = " "
                                            )
                                            LaunchedEffect(Unit) {
                                                if (cart.isEmpty()) {
                                                    cartViewModel.getCart()
                                                }
                                            }
                                        }
                                        Text(text = it.count.toString())
                                        IconButton(onClick = {
                                            cartViewModel.subCount(
                                                it.id,
                                                it.count
                                            )
                                        }) {
                                            Icon(
                                                imageVector = Icons.Default.ArrowForward,
                                                contentDescription = " "
                                            )
                                            LaunchedEffect(Unit) {
                                                if (cart.isEmpty()) {
                                                    cartViewModel.getCart()
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Divider(
            color = C5,
            thickness = 4.dp,
            modifier = Modifier.fillMaxWidth()
        )

//        Spacer(modifier = Modifier.height(16.dp))

        /* DISCOUNT SECTION */
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .background(Color.White, shape = RoundedCornerShape(8.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = "Discount Icon",
                    tint = C1,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "1 Discount is Applies",
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Arrow Forward",
                tint = Color(0xFFA2A2A2),
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        /* PAYMENT SUMMARY SECTION */

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Payment Summary",
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Price",
                    fontSize = 14.sp,
                    color = Color.Black
                )


                Text(
                    text = "$",
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Delivery Fee",
                    fontSize = 14.sp,
                    color = Color.Black
                )
                Row {
                    Text(
                        text = "$2.0",
                        fontSize = 14.sp,
                        color = Color(0xFFA2A2A2),
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "$1.0",
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))

        /*CASH WALLET SECTION*/
        Box(
            modifier = Modifier // Bottom navigation
                .fillMaxWidth()
                .fillMaxHeight()
                .background(color = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Discount Icon",
                        tint = C1,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(9.5.dp))
                    Column {
                        Text(
                            text = "Cash/Wallet",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "5.53$",
                            fontSize = 12.sp,
                            color = C1
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Dropdown Icon",
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { /* Handle order */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = C1,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(text = "Order", color = Color.White, fontSize = 16.sp)
                }
            }
        }

    }
}

