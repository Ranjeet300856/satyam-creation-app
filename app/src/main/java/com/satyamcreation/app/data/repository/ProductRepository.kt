package com.satyamcreation.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.satyamcreation.app.data.model.Banner
import com.satyamcreation.app.data.model.Category
import com.satyamcreation.app.data.model.Product
import com.satyamcreation.app.util.Resource
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class ProductRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val bannerCollection = firestore.collection("banners")
    private val categoryCollection = firestore.collection("categories")
    private val productCollection = firestore.collection("products")

    fun getBanners(): Flow<Resource<List<Banner>>> = callbackFlow {
        trySend(Resource.Loading())
        val listener = bannerCollection.addSnapshotListener { snapshot, error ->
            if(error != null) {
                trySend(
                    Resource.Error(
                        error.localizedMessage ?: "Had trouble loading the banners!"
                    )
                )
                return@addSnapshotListener
            }

            if(snapshot != null) {
                val bannerList = snapshot.documents.mapNotNull { document ->
                    document.toObject(Banner::class.java)?.copy(bannerId = document.id)
                }
                trySend(Resource.Success(bannerList))
            }
        }

        awaitClose { listener.remove() }
    }

    fun getCategories(): Flow<Resource<List<Category>>> = callbackFlow {
        trySend(Resource.Loading())
        val listener = categoryCollection.addSnapshotListener { snapshot, error ->
            if(error != null) {
                trySend(
                    Resource.Error(
                        error.localizedMessage ?: "Had trouble loading the categories!"
                    )
                )
            }

            if(snapshot != null) {
                val categoryList = snapshot.documents.mapNotNull { document ->
                    document.toObject(Category::class.java)?.copy(categoryId = document.id)
                }
                trySend(Resource.Success(categoryList))
            }
        }

        awaitClose { listener.remove() }
    }

    fun getAllProducts(): Flow<Resource<List<Product>>> = callbackFlow {
        trySend(Resource.Loading())
        val listener = productCollection.orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
            if(error != null) {
                trySend(Resource.Error(error.localizedMessage ?: "Had trouble loading the products!"))
                return@addSnapshotListener
            }

            if(snapshot != null) {
                val productList = snapshot.documents.mapNotNull { document ->
                    document.toObject(Product::class.java)?.copy(productId = document.id)
                }
                trySend(Resource.Success(productList))
            }
        }

        awaitClose { listener.remove() }
    }

    fun getProductById(productId: String): Flow<Resource<Product>> = callbackFlow {
        trySend(Resource.Loading())
        val listener = productCollection.document(productId)
            .addSnapshotListener { document, error ->
                if(error != null) {
                    trySend(Resource.Error(error.localizedMessage ?: "Had trouble loading the products!"))
                    return@addSnapshotListener
                }

                val product = document?.toObject(Product::class.java)?.copy(productId = document.id)
                if(document != null && document.exists() && product != null) {
                    trySend(Resource.Success(product))
                } else {
                    trySend(Resource.Error("Product Not Found!"))
                }
            }

        awaitClose { listener.remove() }
    }

    fun getProductsByCategory(categoryId: String): Flow<Resource<List<Product>>> = callbackFlow {
        trySend(Resource.Loading())

        val listener = productCollection
            .whereEqualTo("categoryId", categoryId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error(error.localizedMessage ?: "Products load nahi ho paaye"))
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val productList = snapshot.documents.mapNotNull { doc ->
                        runCatching {
                            doc.toObject(Product::class.java)?.copy(productId = doc.id)
                        }.getOrNull()
                    }
                    trySend(Resource.Success(productList))
                }
            }

        awaitClose { listener.remove() }
    }
}