cmake_minimum_required(VERSION 3.22.1)

project(droidtrail_runtime_helpers C)

add_executable(droidtrail_apt_method_launcher apt_method_launcher.c)

# Android packages native outputs by filename. Keep the .so suffix so AGP places
# this PIE executable in the APK native directory, where Android 16 permits exec.
set_target_properties(
    droidtrail_apt_method_launcher
    PROPERTIES
    OUTPUT_NAME "libdroidtrail_apt_method_launcher.so"
    SUFFIX ""
)

target_compile_options(
    droidtrail_apt_method_launcher
    PRIVATE
    -O2
    -fPIE
    -Wall
    -Wextra
    -Werror
)

target_link_options(
    droidtrail_apt_method_launcher
    PRIVATE
    -pie
    -Wl,-z,relro,-z,now
)
