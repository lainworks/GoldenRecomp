#include "p4g_shaders.h"

namespace p4g {

long extract_shaders(const nxi::GameImage&, const std::string&,
                     std::function<void(int, int)> progress, std::string&) {
    if (progress) progress(1, 1);
    return 0;
}

}  // namespace p4g
