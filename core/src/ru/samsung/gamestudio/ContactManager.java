package ru.samsung.gamestudio;
import static ru.samsung.gamestudio.GameSettings.BULLET_BIT;
import static ru.samsung.gamestudio.GameSettings.SHIP_BIT;
import static ru.samsung.gamestudio.GameSettings.TRASH_BIT;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;

import ru.samsung.gamestudio.objects.GameObject;

public class ContactManager implements ContactListener {
    World world;
    ContactManager contactManager;
    public ContactManager(World world) {
        this.world = world;
        world.setContactListener(this);
    }

    @Override
    public void beginContact(Contact contact) {
        Fixture fixA = contact.getFixtureA();
        Fixture fixB = contact.getFixtureB();

        int cDef = fixA.getFilterData().categoryBits;
        int cDef2 = fixB.getFilterData().categoryBits;

        if ((cDef == TRASH_BIT && cDef2 == BULLET_BIT) ||
                (cDef == BULLET_BIT && cDef2 == TRASH_BIT) ||
                (cDef == TRASH_BIT && cDef2 == SHIP_BIT) ||
                (cDef == SHIP_BIT && cDef2 == TRASH_BIT)) {
            ((GameObject) fixA.getUserData()).hit();
            ((GameObject) fixB.getUserData()).hit();
        }
    }

        @Override
        public void endContact (Contact contact){

        }

        @Override
        public void preSolve (Contact contact, Manifold oldManifold){

        }

        @Override
        public void postSolve (Contact contact, ContactImpulse impulse){

        }
    }

