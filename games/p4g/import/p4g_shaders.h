#pragma once

#include <functional>
#include <string>

#include "nxgame.h"

namespace p4g {

long extract_shaders(const nxi::GameImage& game, const std::string& out_dir,
                     std::function<void(int done, int total)> progress, std::string& error);

}  // namespace p4g
