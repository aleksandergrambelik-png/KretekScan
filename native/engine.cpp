#include <jni.h>
#include <iostream>
#include <string>
#include <cstring>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <unistd.h>

// Fungsi C++ murni buat ngecek port (contoh: port 80 atau 443)
bool is_port_open(const char* ip, int port) {
    int sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock < 0) return false;

    struct sockaddr_in server;
    server.sin_family = AF_INET;
    server.sin_port = htons(port);
    inet_pton(AF_INET, ip, &server.sin_addr);

    // Coba konek (timeout 2 detik)
    struct timeval tv;
    tv.tv_sec = 2;
    tv.tv_usec = 0;
    setsockopt(sock, SOL_SOCKET, SO_SNDTIMEO, (const char*)&tv, sizeof tv);

    if (connect(sock, (struct sockaddr*)&server, sizeof(server)) < 0) {
        close(sock);
        return false;
    }
    close(sock);
    return true;
}

// Ini adalah "Jembatan" JNI supaya Java bisa manggil fungsi C++ di atas
extern "C" JNIEXPORT jboolean JNICALL Java_KretekScan_checkPortNative
  (JNIEnv* env, jobject obj, jstring ip, jint port) {
    
    const char* native_ip = env->GetStringUTFChars(ip, 0);
    bool result = is_port_open(native_ip, port);
    
    env->ReleaseStringUTFChars(ip, native_ip);
    
    return result ? JNI_TRUE : JNI_FALSE;
}
