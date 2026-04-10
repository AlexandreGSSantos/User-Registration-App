package com.nan.userregistrationapp;

// Importa as anotações e classes da biblioteca Room e do Android
import android.content.Context; //classe que representa o contexto da aplicação necessario para acessar recursos

import androidx.room.Database; // Anotação para marcar a classe como um banco de dados Room
import androidx.room.Room;
import androidx.room.RoomDatabase; // Classe base que representa o BD

/*
Anotação @Database define que a classe representa o banco de dados Room
Ela especifica as entidades (tabelas) que o banco irá conter e a versão do BD
*/
    @Database(entities = {User.class}, version = 1)
    public abstract class UserDatabase extends RoomDatabase{
        //Instancia unica singleton do DB

    private static UserDatabase instance;

    //Metodo abstrado que sera implementado pela Room
    //Serve para acessar as operações do DB definidas na UserDao
    public abstract UserDao userDao();

    //Metodo que retorna a instancia do DB
    //O uso da syncronized garante que apenas uma thread possa acessar este metodo por vez, evitando que duas instancias do DB sejam criadas acidentalmente

    public static synchronized UserDatabase getInstance(Context context){

        //Verificar se ja existe uma instancia de DB
        if(instance == null){
            //cria a instancia do DB usando Room
            //usa o contexto da aplicação ára evitar vazamento de memória
            //fallbackToDestructiveMigration - Se houver mudança de versão e não houver migração, o DB será recriado do zero
            instance = Room.databaseBuilder(context.getApplicationContext(), UserDatabase.class, "user_database").fallbackToDestructiveMigration().allowMainThreadQueries().build();
        }

        //Retorna a instancia criada
        return instance;
    }

    }
