// Persona 4 Golden (010062B01525C000, USA v0 BID C433D980688380A6, v131072 BID 66B2B6D53549A636).
// Uses the shared NVN -> Vulkan runtime.
#include <atomic>
#include <cstdlib>

#include <nx/game.h>
#include <nx/runtime.h>

namespace nx {

const game::Info game::kInfo = {
    "p4g",
    "GoldenRecomp",
    0x010062B01525C000ull,
    "git.imnathanzero.goldenrecomp",
    "private/p4g",
    0,
    "C433D980688380A6",
};

void game::after_init() {
#if defined(_WIN32)
    if (!std::getenv("NX_IMAGE_STORAGE")) _putenv_s("NX_IMAGE_STORAGE", "0");
    if (!std::getenv("NX_HUD_1080")) _putenv_s("NX_HUD_1080", "0");
    if (!std::getenv("NX_GAME_LANGUAGES")) _putenv_s("NX_GAME_LANGUAGES", "ja en-us fr de it es ko zh-hans zh-hant");
#else
    setenv("NX_IMAGE_STORAGE", "0", 0);
    setenv("NX_HUD_1080", "0", 0);
    setenv("NX_GAME_LANGUAGES", "ja en-us fr de it es ko zh-hans zh-hant", 0);
#endif
}

void game::renderer_start() {
    static std::atomic<bool> started{false};
    if (started.exchange(true)) return;
#if defined(__ANDROID__)
    const char* light = std::getenv("NX_P4G_LIGHT_PREWARM");
    setenv("NX_PIPE_PREWARM", light && light[0] == '1' ? "1" : "0", 0);
    if (light && light[0] == '1') setenv("NX_PIPE_PREWARM_LOAD", "light", 0);
    setenv("NX_CLEARS_V2", "1", 0);
    // P4G requests 16x AF on ground/walls; 4x looks nearly identical at 720p and saves mobile GPU fillrate.
    setenv("NX_MAX_ANISO", "4", 0);
    setenv("NX_VERTEX_UPLOAD_RANGES", "0", 0);
#endif
}

void game::first_frame() {}

}  // namespace nx
