package com.example.networkkit.data.network

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/**
 *Объект содержащий клиент БД
 *
 *Дата создания: 11.12.2026
 *
 *Номер участника: 1
 */

object SupaBase {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://isgwonjyelvvkulivmkd.supabase.co",
        supabaseKey = "sb_publishable_oZKWsgFajA2rggpCyrCHCQ_49cErs8q"
    ) {
        install(Auth)
        install(Postgrest)
        // install other modules
    }
}