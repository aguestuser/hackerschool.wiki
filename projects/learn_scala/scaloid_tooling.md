### Android Tooling

#### JDK
* make sure you have JDK 7
  * [download link](http://www.oracle.com/technetwork/java/javase/tech/index-jsp-138795.html)


#### Android Suite
* download from ___ and follow instructions
* will automatically install Android SDK and launch Android SDK Manager


#### Android SDK
* can be installed as stand-alone (i didn't do this)
  * brew version is out-of-date?

* from Android Suite install:
  * default install location:
  `~/Library/Android/skd`
  
* after install, set path files in `~/.bashrc` as follows:
  
  ```
  export ANDROID_HOME="/Users/aguest/Library/Android/sdk"
  export PATH=${PATH}:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
  ```
* launch Android SDK Manager
  * launched automatically after install?
  * from welcome dialogue, click "Configure"
  * or from CL: `android sdk` (after setting path)

#### AVD (Android Virtual Device)

* config:
  * choose device, target OS, chipset, memory allocation
  * be sure to allocate enough memory in HAXM to run it! 

* launch
  * from CL: `android avd`
  * from Android Suite: ??

#### HAXM (Hardware Accelarated Execution Manager)

* necessary to make yr emulator not run at snail's pace
* default install doesn't seem to work

* Default Install (doesn't work!):
  * is an option in Android SDK Manager
  * dmg located at: `~/Library/Android/sdk/extras/intel/Hardware_Accelerated_Execution_Manager/`
  * default RAM allocation is 1024, often not enough for emulators
  * to re-install nav to dmg, run package installer, reset memory

* Manual Install
  * [see guide](https://software.intel.com/en-us/android/articles/installation-instructions-for-intel-hardware-accelerated-execution-manager-mac-os-x)
  * [download dmg](https://software.intel.com/en-us/android/articles/intel-hardware-accelerated-execution-manager-end-user-license-agreement-macosx)

* Checks:
  * that it exists:
    `kextstat | grep intel`
    -> look for status message showing that `com.intel.kext.intelhaxm` is loaded
  * to stop (doesn't work):
    `sudo kextunload –b com.intel.kext.intelhaxm`
  * to start (doesn't work):
    `sudo kextload –b com.intel.kext.intelhaxm`
  * to uninstall:
    `sudo /System/Library/Extensions/intelhaxm.kext/Contents/Resources/uninstall.sh`


#### Emulator

* launch
  * from AVD: click 'Start' in appropriate row
  * from CL: `emulator @<avd_name_here>` (include `--verbose` flag for debugging)

* lauch emulator
  * no dice!
  * w/ HAXM: empty white screen
  * w/o HAXM: stuck on floaty android logo screen

* clues:
  * "HAXM driver does not support emulating a 64 bit system image on Intel systems based on Core microarchitecture (Core, Core2 Duo etc.)."
    * source: http://stackoverflow.com/questions/19243490/android-emulator-freezing-osx-10-9-mavericks-with-haxm?rq=1
