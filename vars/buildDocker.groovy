import edu.internet2.jenkins.DockerBuild

def call(env){
  build = new DockerBuild(this, env, readFile('common.bash'))
  echo build.maintainer()
  echo build.imagename()
  echo build.tag()
  build
}