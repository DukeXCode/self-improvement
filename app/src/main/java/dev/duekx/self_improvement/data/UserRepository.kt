package dev.duekx.self_improvement.data

interface UserRepository {
    suspend fun getUser(): User
    suspend fun updateUser(user: User)
}
