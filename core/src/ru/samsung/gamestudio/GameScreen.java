package ru.samsung.gamestudio;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

public class GameScreen extends ScreenAdapter {
    MyGdxGame myGdxGame;

     public GameScreen(MyGdxGame myGdxGame) {
         this.myGdxGame = myGdxGame;
     }


}
