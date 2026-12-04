/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.func.app.domain;

import com.glory.foundation.basic.crypto.CryptoType;
import com.glory.foundation.basic.crypto.domain.CryptoResult;

/**
 * @author YY
 * @date 2026/11/5
 * @description: TODO
 */
public class RSACryptoResult extends CryptoResult {
    private String publicKey;
    private String privateKey;
    public RSACryptoResult() {
    }

    public RSACryptoResult( String publicKey, String privateKey) {
        setType(CryptoType.RSA);
        this.publicKey = publicKey;
        this.privateKey = privateKey;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }
}
