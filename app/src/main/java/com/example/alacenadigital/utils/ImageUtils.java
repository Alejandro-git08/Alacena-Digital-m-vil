package com.example.alacenadigital.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

import java.io.ByteArrayOutputStream;

public class ImageUtils {

    public static String bitmapToBase64(Bitmap bitmap){

        ByteArrayOutputStream baos =
                new ByteArrayOutputStream();

        bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                80,
                baos);

        byte[] bytes = baos.toByteArray();

        return Base64.encodeToString(
                bytes,
                Base64.DEFAULT);

    }

    public static Bitmap base64ToBitmap(String base64){

        try{

            byte[] bytes =
                    Base64.decode(
                            base64,
                            Base64.DEFAULT);

            return BitmapFactory.decodeByteArray(
                    bytes,
                    0,
                    bytes.length);

        }catch(Exception e){

            return null;

        }

    }

}
