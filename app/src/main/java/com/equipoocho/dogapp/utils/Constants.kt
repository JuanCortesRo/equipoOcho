package com.equipoocho.dogapp.utils

/** Valores fijos de la app: base de datos local y API dog.ceo. */
object Constants {
    const val NAME_BD = "dogapp.db"

    /** Debe terminar en "/": Retrofit resuelve los endpoints relativos a esta URL. */
    const val BASE_URL = "https://dog.ceo/api/"

    /** Lista de todas las razas. */
    const val END_POINT_BREEDS = "breeds/list/all"

    /** Imagen aleatoria de una raza; {breed} se reemplaza por la raza, en minúscula. */
    const val END_POINT_BREED_IMAGE = "breed/{breed}/images/random"
}
