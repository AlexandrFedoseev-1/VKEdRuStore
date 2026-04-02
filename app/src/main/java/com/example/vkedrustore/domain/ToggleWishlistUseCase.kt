package com.example.vkedrustore.domain


class ToggleWishlistUseCase (
    private val appDetailsRepository: AppDetailsRepository,
) {
    suspend operator fun invoke(id: String) {
        appDetailsRepository.toggleWishlist(id)
    }
}